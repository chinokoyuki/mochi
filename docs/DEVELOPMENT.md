# 开发指南

> 相关：[架构说明](ARCHITECTURE.md) · [功能清单](FEATURES.md) · [文档索引](README.md)

## 环境与运行

1. 安装 **JDK 17**，并通过 `JAVA_HOME` 或 Android Studio 的 Gradle JDK 设置选择它。
2. 安装 **Android SDK Platform 35** 和 Platform-Tools。Android Studio 可自动生成本地 SDK 配置，也可设置 `ANDROID_HOME`。
3. 在仓库根目录运行 Gradle Wrapper。初次构建需要联网下载依赖。

**macOS / Linux：**

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:lintDebug
```

**Windows (PowerShell)：**

```powershell
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:lintDebug
```

**可选网络镜像**：默认使用 Google 与 Maven Central 官方源（适配 GitHub Actions CI 及全球开发者）。若身处中国大陆需优先走阿里云 Maven 镜像，可为任意命令附加：

```bash
./gradlew :app:testDebugUnitTest -PuseChinaMirrors=true
```

调试 APK 位于 `app/build/outputs/apk/debug/app-debug.apk`，对应应用标识为 `com.mochi.ledger.v3.debug`。发布构建由维护者在本机配置签名，签名文件与口令始终留在本机。

## 持续集成（CI）

仓库已接入 GitHub Actions：

- **Android CI（`.github/workflows/ci.yml`）**：在推送到 `main` 或发起 Pull Request 时自动运行单元测试、Android Lint 与 Debug APK 构建，并上传构建产物与 Lint 报告。
- **自动发布（`.github/workflows/release.yml`）**：推送 `v*` 标签时自动构建预览安装包、生成 `SHA256SUMS.txt` 并创建 GitHub Release。

## 目录结构

| 路径 | 内容 |
| --- | --- |
| `app/src/main/java/com/mochi/ledger/ui` | Compose 页面、双主题令牌、导航和共享交互 |
| `app/src/main/java/com/mochi/ledger/data` | Room、账单导入、导出与加密备份 |
| `app/src/main/java/com/mochi/ledger/domain` | 记账、账户、账期和统计规则（纯 Kotlin） |
| `app/src/test` | 单元测试与 Robolectric 界面测试 |
| `app/schemas` | Room 数据库结构快照（v1–v6） |
| `docs` | 设计资产、文档与模拟数据截图 |

默认测试使用代码里的模拟数据。依赖外部账单或未随仓库提供的表格样本的用例，在样本缺失时跳过。带真实账单的测试仅供本机验证，提交前请清理样本与输出。

## 第三方字体

`mochi_serif.otf` 为 Noto Serif CJK SC 字体子集。许可证随 APK 打包，也可在仓库中查看 [SIL OFL 1.1](../app/src/main/assets/licenses/NotoSerifCJK-OFL.txt)。
