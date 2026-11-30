# 安装 Mochi

Mochi 支持 **Android 8.0 及以上**。仓库当前提供 **3.0.0 调试预览版**。

## 下载安装包

1. 打开 [3.0.0 预览版发布页][preview]。
2. 在 **Assets** 下载 `Mochi-v3.0.0-debug.apk`。同一处的 `SHA256SUMS.txt` 提供文件校验值。
3. 在 Android 上打开 APK，按系统提示安装，然后进入 Mochi 开始记账。

可选校验。在 PowerShell 中运行下方命令，将结果与发布页的校验值对照：

```powershell
Get-FileHash .\Mochi-v3.0.0-debug.apk -Algorithm SHA256
```

macOS 或 Linux 可用 `shasum -a 256 Mochi-v3.0.0-debug.apk`。

## 已有账本

预览包使用独立应用标识 `com.mochi.ledger.v3.debug`，可以和正式包并存。两个应用各自保存数据。换包或换机时，从原应用导出备份，再在目标应用恢复。恢复会替换目标应用中的全部账本，操作前先备份目标账本。

安装完成后，参阅[记账、导入与备份说明](USAGE.md)。打算自行编译时，参阅[开发指南](DEVELOPMENT.md)。

[preview]: https://github.com/zerolyx/mochi-android/releases/tag/v3.0.0-preview
