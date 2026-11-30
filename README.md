# Mochi · 糯记

面向日常生活的 Android 本地记账软件。先把每笔账记清楚，再用图表和可回查的明细理解消费变化。

## 下载

从 [GitHub Releases](https://github.com/zerolyx/mochi-android/releases) 下载 APK，并用同页提供的 SHA-256 校验值核对文件。当前提供的是 **3.0.0 调试预览版**，支持 Android 8.0 及以上。调试包使用独立应用标识 `com.mochi.ledger.v3.debug`，可与已安装的正式版并存。两个版本各自保存账本，迁移数据请使用应用内的备份与恢复。

| 首页 | 统计 |
| --- | --- |
| ![Mochi 首页](docs/screenshots/home.png) | ![Mochi 统计](docs/screenshots/statistics.png) |

## 主要功能

- 手动记账、一句话记账、历史补记与二级分类
- 微信支付与支付宝 CSV/XLSX 预览导入、核对、查重和退款关联
- 按日期查账、批量编辑、CSV 导出、自定义账期与预算
- 支出趋势、分类、商户与周期分析，可下钻到交易
- 资产和负债账户、拆分付款、余额核对及本地备份

账本和导入文件在本机处理。导入流水可进入账单和统计，账户余额由单独的资金流水维护。操作说明见[使用与数据说明](docs/USAGE.md)。

## 开发

需要 JDK 17 和 Android SDK 35。工程使用 Kotlin、Jetpack Compose、Room 和 Gradle Wrapper。

```powershell
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest
```

macOS 和 Linux 使用 `./gradlew`。完整环境配置、构建产物和测试说明见[开发指南](docs/DEVELOPMENT.md)。本次更新见[变更记录](CHANGELOG.md)。
