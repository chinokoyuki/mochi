# 界面图册

下面是从 Mochi 调试版本生成的界面，使用合成账本。点击图片可打开原尺寸。深色界面与浅色界面采用相同的功能和布局。

## 记账与查账

<p>
  <a href="screenshots/light/01-home.png"><img src="screenshots/light/01-home.png" alt="首页，显示本月支出和最近账单" width="168"></a>
  <a href="screenshots/light/03-entry.png"><img src="screenshots/light/03-entry.png" alt="手动记账，金额键盘与分类入口" width="168"></a>
  <a href="screenshots/light/05-bills.png"><img src="screenshots/light/05-bills.png" alt="全部账单，按日显示记录并可筛选" width="168"></a>
</p>

首页 · 记一笔 · 全部账单

## 统计、资产与管理

<p>
  <a href="screenshots/light/02-statistics.png"><img src="screenshots/light/02-statistics.png" alt="统计概览，净支出与每日支出趋势" width="168"></a>
  <a href="screenshots/light/04-assets.png"><img src="screenshots/light/04-assets.png" alt="资产，账户净额与账户分组" width="168"></a>
  <a href="screenshots/light/06-profile.png"><img src="screenshots/light/06-profile.png" alt="我的，账本与管理工具" width="168"></a>
</p>

统计 · 资产 · 我的

## 深色界面

<p>
  <a href="screenshots/dark/01-assets.png"><img src="screenshots/dark/01-assets.png" alt="深色主题下的资产界面" width="168"></a>
  <a href="screenshots/dark/02-manage.png"><img src="screenshots/dark/02-manage.png" alt="深色主题下的数据与设置" width="168"></a>
</p>

深色资产 · 深色管理

## 截图来源与更新

截图由 Robolectric 原生图形渲染生成。首页封面和流程图使用这些截图排版，其中封面的两张界面只截取了上半部分。在应用有明显的界面变化时，可以重新运行截图测试并同步更新相关图。

```bash
./gradlew :app:testDebugUnitTest --tests "com.mochi.ledger.ui.MochiScreenshotTest"
```

输出在 `app/build/screenshots/`。用相应文件更新 `docs/screenshots/`。

| 测试输出 | 归档文件 |
| --- | --- |
| `00_home.png` | `light/01-home.png` |
| `01_stats_overview.png` | `light/02-statistics.png` |
| `03_entry.png` | `light/03-entry.png` |
| `02_assets.png` | `light/04-assets.png` |
| `06_bills.png` | `light/05-bills.png` |
| `04_me.png` | `light/06-profile.png` |
| `02b_assets_dark.png` | `dark/01-assets.png` |
| `04d_management_dark.png` | `dark/02-manage.png` |

[查看配色](assets/palette.svg) · [查看原版封面设计](assets/banner.svg) · [返回文档索引](README.md)
