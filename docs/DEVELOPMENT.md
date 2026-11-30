# 开发指南

> 相关：[架构说明](ARCHITECTURE.md) · [功能清单](FEATURES.md) · [文档索引](README.md)

## 环境与运行

1. 安装 JDK 17，并通过 `JAVA_HOME` 或 Android Studio 的 Gradle JDK 设置选择它。
2. 安装 Android SDK Platform 35 和 Platform-Tools。Android Studio 可自动生成本地 SDK 配置，也可设置 `ANDROID_HOME`。
3. 在仓库根目录运行 Gradle Wrapper。初次构建需要联网下载依赖。

```powershell
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:lintDebug
```

调试 APK 位于 `app/build/outputs/apk/debug/app-debug.apk`。对应应用标识是 `com.mochi.ledger.v3.debug`。发布构建由维护者在本机配置签名，签名文件与密码应始终留在本机。正式安装包和调试预览包使用不同应用标识及签名。

## 目录

| 路径 | 内容 |
| --- | --- |
| `app/src/main/java/com/mochi/ledger/ui` | Compose 页面、导航和共享交互 |
| `app/src/main/java/com/mochi/ledger/data` | Room、账单导入、导出与备份 |
| `app/src/main/java/com/mochi/ledger/domain` | 记账、账户、账期和统计规则 |
| `app/src/test` | 单元测试与 Robolectric 界面测试 |
| `app/schemas` | Room 数据库结构快照 |
| `docs` | 开发、使用说明与模拟数据截图 |

默认测试使用代码里的模拟数据。依赖外部账单或未随仓库提供的表格样本的用例，在样本缺失时跳过。带真实账单的测试仅供本机验证，提交前清理样本与输出。

## 第三方字体

`mochi_serif.otf` 为 Noto Serif CJK SC 字体子集。许可证随 APK 打包，也可在仓库中查看 [SIL OFL 1.1](../app/src/main/assets/licenses/NotoSerifCJK-OFL.txt)。
