<div align="center">
  <img src="docs/assets/banner.svg" width="100%" alt="Mochi 糯记 — 本地优先的 Android 记账应用">
  <br><br>
  <a href="https://github.com/zerolyx/mochi-android/stargazers"><img src="https://img.shields.io/github/stars/zerolyx/mochi-android?style=flat-square&labelColor=2B4C3F&color=4A7359" alt="Stars"></a>
  <img src="https://img.shields.io/badge/Android-8.0%2B-2B4C3F?style=flat-square&logo=android&logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/Kotlin-2.0.21-2B4C3F?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin 2.0.21">
  <img src="https://img.shields.io/badge/Jetpack%20Compose-BOM%202024.12-2B4C3F?style=flat-square&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose">
  <img src="https://img.shields.io/badge/%E7%A6%BB%E7%BA%BF-%E6%97%A0%E7%BD%91%E7%BB%9C%E6%9D%83%E9%99%90-4A7359?style=flat-square" alt="离线，无网络权限">
  <img src="https://img.shields.io/badge/License-MIT-C96442?style=flat-square" alt="MIT License">
</div>

<div align="center">
  <h3>先把每一笔记清楚，再看懂钱的去向。</h3>
  <p>一个不联网、不注册、不投广告的 Android 记账应用。<br>
  账本只存在这台设备上，财务口径写在代码里，而不是写在文案里。</p>
</div>

---

## 界面

<p align="center">
  <img src="docs/screenshots/light/01-home.png" width="232" alt="首页：月度支出、收入与结余、最近流水">
  <img src="docs/screenshots/light/02-statistics.png" width="232" alt="统计：范围与分析视图分离、每日趋势">
  <img src="docs/screenshots/light/03-entry.png" width="232" alt="记一笔：整数分键盘、分类网格">
</p>
<p align="center">
  <sub>首页 · 统计 · 记一笔</sub>
</p>

<p align="center">
  <img src="docs/screenshots/light/04-assets.png" width="232" alt="资产：净资产、资产负债分组">
  <img src="docs/screenshots/light/05-bills.png" width="232" alt="全部账单：按日分组、筛选与汇总">
  <img src="docs/screenshots/light/06-profile.png" width="232" alt="我的：账本统计、财务工具、数据与设置">
</p>
<p align="center">
  <sub>资产 · 全部账单 · 我的</sub>
</p>

<p align="center">
  <img src="docs/screenshots/dark/01-assets.png" width="232" alt="深色主题：资产页">
  <img src="docs/screenshots/dark/02-manage.png" width="232" alt="深色主题：数据与设置">
</p>
<p align="center">
  <sub>深色主题：暖纸换成墨底，松墨提亮成苔绿，不靠纯黑硬撑对比度</sub>
</p>

<sub>截图由 Robolectric 原生图形渲染，账本为合成样例；生成方式见 <a href="docs/SCREENSHOTS.md">docs/SCREENSHOTS.md</a>。</sub>

## 它解决什么问题

市面上的记账 App 大多"记得上"，但记完之后账对不上：导入一笔账单顺手改了余额、报销到账被算成收入、退款冲掉的是这个月的预算。Mochi 把力气花在**口径**上。

| 原则 | 具体做法 |
| :--- | :--- |
| **统计只读流水** | 转账、借贷本金、报销到账、退款都不计入普通收支；趋势、分类、商户的合计必须等于明细合计，有断言守着 |
| **导入不碰资产** | 微信/支付宝账单只写账本、批次与逐行审计记录；账户余额由独立的资金流水维护，导入后余额必然不变 |
| **金额只有整数分** | 全链路 `Long` 存分，显示才转元；统计不做浮点累加，不存在"差一分"的漂移 |
| **备份先校验再落盘** | 恢复前完整校验结构、版本与校验和，通过才在事务里替换，失败回滚并保留旧账本 |

## 功能

| 功能模块 | 能做什么 |
| :--- | :--- |
| **记账** | 支出 / 收入 / 转账三态、整数分键盘与算式、二级分类、标签、模板、记账记忆、一句话速记、连续记账、草稿与回收站 |
| **账单** | 月份切换、全文搜索、类型 / 分类 / 账户 / 金额筛选、按日分组与小计、多选批量修正、日历视图、分批加载 |
| **导入** | 微信支付与支付宝 CSV / XLSX 预览导入，表头识别、方向判定、疑似重复提示、逐行修正、批次撤销（保留审计） |
| **分析** | 近 7/30/90 天、本月、上月、近半年、本年与自定义范围；趋势、分类、商户、日历多维分析，全部可下钻回明细 |
| **资产** | 资产 / 负债分组、账户详情、账户间转账、信用卡账期与额度、余额盘点、归档保护 |
| **计划** | 月预算与分类额度、固定开销规则与提醒、储蓄目标、借还款、报销 |
| **数据** | CSV 导出、整库 JSON 备份（可加密）、自动备份、数据体检、旧版 v2/v3 备份导入 |

## 设计与实现

<p align="center">
  <img src="docs/assets/palette.svg" width="100%" alt="配色：暖纸、墨、松墨、苔绿、柔珊瑚、麦金">
</p>

界面没有套 Material 默认色板：底色是暖纸，主色是松墨，唯一的强调色留给支出与警戒，数字用衬线字阶单独排——记账的"账"本来就该有纸感。深色主题不是简单反色，而是把纸换成墨、把松墨提亮成苔绿，保证长时间看账不刺眼。

<p align="center">
  <img src="docs/assets/architecture.svg" width="100%" alt="分层架构：ui 调用 MochiViewModel，向下依赖 domain 与 data，data 落到 Room">
</p>

| 指标 | 数值 |
| :--- | :--- |
| Kotlin 主代码 | 47,210 行 / 89 个文件 |
| 测试代码 | 6,273 行 / 29 个文件 / 215 个用例 |
| 数据库 | Room schema v6，v1→v6 全量迁移有测试 |
| 兼容 | Android 8.0（API 26）– Android 15（API 35） |
| Release APK | 2.8 MB |
| 网络权限 | 无 |

## 财务不变量

这些规则写在 `domain/` 与 Repository 里，并由测试锁死，不是文档里的一句承诺：

1. 账户余额 = 期初余额 + 开账日之后的资金流水；资产支出为负，信用卡消费欠款为正。
2. 转账只写两条资金流水，不计收入也不计支出；信用卡还款同时减少资产与负债。
3. 导入的流水只写账本，`affectsAssets` 恒为 `false`，永不写资金流水。
4. 退款必须关联原支出，累计退款不得超过原金额；报销到账不是普通收入。
5. 借入 / 借出本金不计收支，利息与手续费单独作为支出。
6. 时间范围与分析视图是两个独立维度，切换其一不改变另一个。
7. 空数据不画假趋势；样本不足时明确写出"本期仅 N 笔"。

## 快速开始

需要 JDK 17 与 Android SDK 35，工程自带 Gradle Wrapper。

```bash
git clone https://github.com/zerolyx/mochi-android.git
cd mochi-android

./gradlew :app:assembleDebug     # Windows: .\gradlew.bat
./gradlew :app:testDebugUnitTest
./gradlew :app:lintDebug
```

调试包应用标识为 `com.mochi.ledger.v3.debug`，可与正式版并存、各自保存账本。产物在 `app/build/outputs/apk/debug/`。发布构建需要本机签名配置，签名文件与口令不要提交到仓库。环境和产物细节见 [开发指南](docs/DEVELOPMENT.md)。

## 项目结构

```
mochi-android/
├── app/src/main/java/com/mochi/ledger/
│   ├── data/         Room 实体与 DAO、Repository、导入解析、备份、CSV
│   ├── domain/       金额、记账规则、统计引擎、账期、速记解析
│   ├── ui/           首页 / 账单 / 记账 / 详情 / 导入 / 统计 / 资产 / 管理
│   ├── notification/ 固定开销提醒
│   └── ui/theme/     色板、字阶与深色主题
├── app/src/test/     单元、契约、Robolectric 界面与截图测试
├── app/schemas/      Room 结构快照（v1–v6）
└── docs/             架构、功能、开发、使用与截图说明
```

## 文档

| 文档 | 内容 | 什么时候看 |
| :--- | :--- | :--- |
| [架构说明](docs/ARCHITECTURE.md) | 数据模型、余额方向矩阵、写入流程与关键边界 | 想改数据层之前 |
| [功能清单](docs/FEATURES.md) | S01–S18 逐项实现状态与已知缺口 | 想知道哪些还没做完 |
| [开发指南](docs/DEVELOPMENT.md) | 环境、构建、产物与字体许可 | 第一次跑起来之前 |
| [使用说明](docs/USAGE.md) | 记账、导入、导出与换机迁移 | 装好之后第一件事 |
| [截图说明](docs/SCREENSHOTS.md) | 截图来源与重新生成方式 | 想自己出一套图 |
| [变更记录](CHANGELOG.md) | 版本演进 | 升级前对比 |

## 路线图

| 改进方向 | 具体内容 | 状态 |
| :--- | :--- | :--- |
| 速记 | 截图 OCR 与离线语音转写接入 | 计划中 |
| 性能 | 账单分页改 Paging3，5 万条以上流水优化 | 计划中 |
| 大屏 | 平板双栏主从布局（列表与详情同屏） | 计划中 |
| 兼容 | 官方账单格式变体的真机样本验证 | 待样本 |
| 质量 | Android CI 构建与静态检查 | 计划中 |

## 已知限制

- 截图 OCR 与离线语音**未接入**，界面上明说，不放假按钮。
- 账单解析覆盖合成样本与常见列名，官方导出的格式变体仍需要真实文件验证。
- 固定开销提醒是 WorkManager 每日检查加系统通知，不是精确闹钟，省电策略可能延后。
- 数据库层没有声明 ForeignKey，靠事务、恢复后行数校验与只读数据体检兜底。
- 真机验证集中在单台小米机型；平板与 TalkBack 全链路仍未覆盖。
- Release 包在 MIUI 上安装被系统拒绝，功能验收在 debug 包完成。

## 参与

欢迎开 issue 讨论记账口径与交互；提交代码前请读 [CONTRIBUTING.md](CONTRIBUTING.md)。安全问题请走 [SECURITY.md](SECURITY.md)，不要在公开 issue 里贴敏感数据。

## 许可

代码以 [MIT](LICENSE) 发布。内置的 `mochi_serif.otf` 是 Noto Serif CJK SC 的子集，遵循 [SIL OFL 1.1](app/src/main/assets/licenses/NotoSerifCJK-OFL.txt)。

<div align="center">
  <sub>Mochi · 糯记 —— 账要记清楚，钱才看得懂。</sub>
</div>
