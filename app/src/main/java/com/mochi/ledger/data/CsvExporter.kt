package com.mochi.ledger.data

import java.math.BigDecimal
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

object CsvExporter {
    private val dateTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    fun entries(
        entries: List<EntryEntity>,
        categories: Map<String, CategoryEntity>,
        accounts: Map<String, AccountEntity>,
        zone: ZoneId = ZoneId.systemDefault(),
        tags: Map<String, List<String>> = emptyMap(),
    ): String = buildString {
        append('\uFEFF')
        append("日期,类型,金额,分类,商户,备注,账户,对方账户,标签,来源,是否影响资产,关联流水,流水ID,时间是否精确,币种,原币金额,汇率,拆分,付款分配,平台状态\n")
        entries.sortedBy { it.occurredAt }.forEach { entry ->
            val category = entry.categoryId?.let { categories[it] }
            val categoryPath = category?.let { child ->
                val parent = child.parentId?.let { categories[it] }
                if (parent != null) "${parent.name}/${child.name}" else child.name
            }.orEmpty()
            val account = entry.primaryAccountId?.let { accounts[it]?.name }.orEmpty()
            val counter = entry.counterAccountId?.let { accounts[it]?.name }.orEmpty()
            row(
                Instant.ofEpochMilli(entry.occurredAt).atZone(zone).format(dateTime),
                EntryType.label(entry.type),
                BigDecimal.valueOf(entry.amountMinor).movePointLeft(2).setScale(2).toPlainString(),
                categoryPath,
                entry.merchant,
                entry.note,
                account,
                counter,
                tags[entry.id].orEmpty().joinToString("|"),
                entry.source,
                if (entry.affectsAssets) "是" else "否",
                entry.linkedEntryId.orEmpty(),
                entry.id,
                if (entry.timeKnown) "是" else "否",
                entry.currency,
                entry.originalAmountMinor?.let {
                    BigDecimal.valueOf(it)
                        .movePointLeft(CurrencyUnits.of(entry.currency).decimals)
                        .setScale(CurrencyUnits.of(entry.currency).decimals)
                        .toPlainString()
                }.orEmpty(),
                BigDecimal.valueOf(entry.rateMicros).movePointLeft(6).stripTrailingZeros().toPlainString(),
                EntryMeta.splits(entry.splitsJson).joinToString("|") {
                    "${categories[it.categoryId]?.name ?: "未分类"}:${BigDecimal.valueOf(it.amountMinor).movePointLeft(2).toPlainString()}"
                },
                EntryMeta.payments(entry.paymentsJson).joinToString("|") {
                    "${accounts[it.accountId]?.name ?: it.accountId}:${BigDecimal.valueOf(it.amountMinor).movePointLeft(2).toPlainString()}"
                },
                entry.platformStatus,
            )
        }
    }

    private fun StringBuilder.row(vararg values: String) {
        values.forEachIndexed { index, value ->
            if (index > 0) append(',')
            append(escape(value))
        }
        append('\n')
    }

    private fun escape(value: String): String {
        val needsQuote = value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }
        val escaped = value.replace("\"", "\"\"")
        return if (needsQuote) "\"$escaped\"" else escaped
    }
}
