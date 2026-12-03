# 界面图册

下面是从 Mochi 调试版本生成的界面，使用模拟账本。点击任意图片可打开原尺寸；浅色（柔光暖纸）与深色（深夜深墨）采用一致的功能结构与排版层级。

## 核心记账与查账（浅色）

<p>
  <a href="screenshots/light/01-home.png"><img src="screenshots/light/01-home.png" alt="首页，显示本月支出和最近账单" width="180"></a>
  <a href="screenshots/light/03-entry.png"><img src="screenshots/light/03-entry.png" alt="手动记账，金额键盘与莫兰迪分类入口" width="180"></a>
  <a href="screenshots/light/05-bills.png"><img src="screenshots/light/05-bills.png" alt="全部账单，按日显示记录并可筛选" width="180"></a>
  <a href="screenshots/light/07-import.png"><img src="screenshots/light/07-import.png" alt="账单导入预览，支持微信与支付宝账单核对" width="180"></a>
</p>

首页 · 记一笔 · 全部账单 · 账单导入预览

## 统计、资产与管理（浅色）

<p>
  <a href="screenshots/light/02-statistics.png"><img src="screenshots/light/02-statistics.png" alt="统计概览，净支出与每日支出趋势" width="180"></a>
  <a href="screenshots/light/08-category-detail.png"><img src="screenshots/light/08-category-detail.png" alt="分类下钻详情，二级分类与商户分布" width="180"></a>
  <a href="screenshots/light/04-assets.png"><img src="screenshots/light/04-assets.png" alt="资产，账户净额与账户分组" width="180"></a>
  <a href="screenshots/light/06-profile.png"><img src="screenshots/light/06-profile.png" alt="我的，账本与管理工具" width="180"></a>
</p>

统计概览 · 分类下钻 · 资产 · 我的

## 深夜深墨主题（深色）

<p>
  <a href="screenshots/dark/00-home.png"><img src="screenshots/dark/00-home.png" alt="深色主题下的首页" width="180"></a>
  <a href="screenshots/dark/03-statistics.png"><img src="screenshots/dark/03-statistics.png" alt="深色主题下的统计趋势" width="180"></a>
  <a href="screenshots/dark/01-assets.png"><img src="screenshots/dark/01-assets.png" alt="深色主题下的资产界面" width="180"></a>
  <a href="screenshots/dark/02-manage.png"><img src="screenshots/dark/02-manage.png" alt="深色主题下的数据与设置" width="180"></a>
</p>

深色首页 · 深色统计 · 深色资产 · 深色管理

## 截图来源与更新

截图由 Robolectric 原生图形渲染生成，仓库封面与双主题展示图均基于这些原生截图编排合成。界面发生明显调整时，可重新运行截图测试并同步更新：

```bash
./gradlew :app:testDebugUnitTest --tests "com.mochi.ledger.ui.MochiScreenshotTest"
```

输出目录位于 `app/build/screenshots/`，对照下表更新 `docs/screenshots/`：

| 测试输出 | 归档路径 |
| --- | --- |
| `00_home.png` | `light/01-home.png` |
| `01_stats_overview.png` | `light/02-statistics.png` |
| `03_entry.png` | `light/03-entry.png` |
| `02_assets.png` | `light/04-assets.png` |
| `06_bills.png` | `light/05-bills.png` |
| `04_me.png` | `light/06-profile.png` |
| `02b_assets_dark.png` | `dark/01-assets.png` |
| `04d_management_dark.png` | `dark/02-manage.png` |

[查看浅色配色](assets/palette.svg) · [查看深色配色](assets/palette-dark.svg) · [返回文档索引](README.md)
