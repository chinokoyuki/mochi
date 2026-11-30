package com.mochi.ledger.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.mochi.ledger.MainActivity
import com.mochi.ledger.R
import com.mochi.ledger.data.EntryEntity
import com.mochi.ledger.data.EntryType
import com.mochi.ledger.data.MochiDatabase
import com.mochi.ledger.data.MochiRepository
import com.mochi.ledger.domain.BillingCycle
import com.mochi.ledger.domain.Money
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate

internal fun computeWidgetNetExpenseMinor(entries: List<EntryEntity>): Long {
    val expenseIds = entries.asSequence()
        .filter { it.type == EntryType.EXPENSE }
        .map { it.id }
        .toSet()
    val grossExpense = entries.asSequence()
        .filter { it.type == EntryType.EXPENSE }
        .sumOf { it.amountMinor }
    val linkedRefund = entries.asSequence()
        .filter { it.type == EntryType.REFUND && it.linkedEntryId in expenseIds }
        .sumOf { it.amountMinor }
    return (grossExpense - linkedRefund).coerceAtLeast(0L)
}

class MochiWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
    ) {
        val pending = goAsync()
        val prefs = context.getSharedPreferences("mochi_prefs", Context.MODE_PRIVATE)
        val startDay = prefs.getInt("month_start_day", 1).coerceIn(1, 28)
        val masked = prefs.getBoolean("mask_amounts", false)
        CoroutineScope(Dispatchers.IO).launch {
            val (titleText, amountText) = runCatching {
                val db = MochiDatabase.build(context)
                try {
                    val repo = MochiRepository(db)
                    val ledger = repo.ledgersNow().firstOrNull()
                    if (ledger == null) {
                        "本月净支出" to "¥0.00"
                    } else {
                        val billingMonth = BillingCycle.currentBillingMonth(LocalDate.now(), startDay)
                        val entries = repo.entriesForMonth(ledger.id, billingMonth, startDay = startDay)
                        val net = computeWidgetNetExpenseMinor(entries)
                        val budget = repo.monthlyBudget(ledger.id, billingMonth)
                        val header = when {
                            budget == null || budget.totalMinor <= 0L -> "本月净支出"
                            masked -> "本月净支出 · 已设预算"
                            net > budget.totalMinor -> "本月净支出 · 超预算 ${Money.formatMinor(net - budget.totalMinor)}"
                            else -> "本月净支出 · 预算剩 ${Money.formatMinor(budget.totalMinor - net)}"
                        }
                        header to Money.formatMinor(net)
                    }
                } finally {
                    db.close()
                }
            }.getOrDefault("本月净支出" to "¥0.00")
            withContext(Dispatchers.Main) {
                appWidgetManager.getAppWidgetIds(
                    ComponentName(context, MochiWidgetProvider::class.java),
                ).forEach { id ->
                    val views = RemoteViews(context.packageName, R.layout.widget_mochi)
                    views.setTextViewText(R.id.widget_title, titleText)
                    views.setTextViewText(R.id.widget_amount, if (masked) "¥•••" else amountText)
                    val intent = Intent(context, MainActivity::class.java).apply {
                        data = android.net.Uri.parse("mochi://shortcut/record")
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    }
                    val click = PendingIntent.getActivity(
                        context,
                        0,
                        intent,
                        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
                    )
                    views.setOnClickPendingIntent(R.id.widget_amount, click)
                    views.setOnClickPendingIntent(R.id.widget_title, click)
                    appWidgetManager.updateAppWidget(id, views)
                }
                pending.finish()
            }
        }
    }

    companion object {
        fun refresh(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, MochiWidgetProvider::class.java))
            if (ids.isEmpty()) return
            manager.notifyAppWidgetViewDataChanged(ids, R.id.widget_amount)
            val intent = Intent(context, MochiWidgetProvider::class.java).apply {
                action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids)
            }
            context.sendBroadcast(intent)
        }
    }
}
