# 截图说明

## 来源

仓库里的截图全部由 **Robolectric 原生图形渲染**生成，账本为代码里的合成样例，不是真机截图。这个选择的理由：截图可以随代码重新生成，不会出现"界面早改了、图还是旧的"。真机手感需要自己装包验证。

## 目录

| 文件 | 页面 | 覆盖 |
| :--- | :--- | :--- |
| `light/01-home.png` | 首页 | 月度支出、收入与结余、日均、快速记账、最近流水 |
| `light/02-statistics.png` | 统计 | 范围与分析视图分离、每日趋势、数据摘要 |
| `light/03-entry.png` | 记一笔 | 类型切换、最近分类、分类网格、整数分键盘 |
| `light/04-assets.png` | 资产 | 净资产、资产 / 负债分组、余额趋势 |
| `light/05-bills.png` | 全部账单 | 筛选、按日分组与小计、批量选择入口 |
| `light/06-profile.png` | 我的 | 账本统计、财务工具、分类与模板 |
| `dark/01-assets.png` | 资产（深色） | 墨底 + 苔绿主色的对比度 |
| `dark/02-manage.png` | 数据与设置（深色） | 深色下的分组卡片与图标 |

## 重新生成

```bash
./gradlew :app:testDebugUnitTest --tests "com.mochi.ledger.ui.MochiScreenshotTest"
```

输出目录是 `app/build/screenshots/`。该目录在 `.gitignore` 中，更新仓库截图时按需归档：

```bash
cp app/build/screenshots/00_home.png        docs/screenshots/light/01-home.png
cp app/build/screenshots/01_stats_overview.png docs/screenshots/light/02-statistics.png
cp app/build/screenshots/03_entry.png       docs/screenshots/light/03-entry.png
cp app/build/screenshots/02_assets.png      docs/screenshots/light/04-assets.png
cp app/build/screenshots/06_bills.png       docs/screenshots/light/05-bills.png
cp app/build/screenshots/04_me.png          docs/screenshots/light/06-profile.png
cp app/build/screenshots/02b_assets_dark.png docs/screenshots/dark/01-assets.png
cp app/build/screenshots/04d_management_dark.png docs/screenshots/dark/02-manage.png
```

界面有实质变化时请一并更新这些图，否则 README 会与实际不符。
