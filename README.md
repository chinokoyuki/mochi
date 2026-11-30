<h1><img src="docs/assets/readme-cover.png" alt="Mochi · 糯记，Android 本地账本" width="1280"></h1>

在 Android 上记录日常开销、导入历史账单，再从图表追到具体交易。账本保存在设备上，无需注册。

**[下载预览版][preview]** · [安装指南](docs/INSTALL.md) · [界面图册](docs/SCREENSHOTS.md) · [从源码运行](docs/DEVELOPMENT.md)

Android 8.0+ · 3.0.0 调试预览 · [MIT](LICENSE)

## 从记账到复盘

- **记一笔** — 手动输入金额和二级分类，或用一句话生成草稿。支持补记、连续记账和拆分付款。
- **整理旧账** — 预览微信支付和支付宝的 CSV / XLSX 账单，核对疑似重复、修正记录，再确认写入。
- **看懂净支出** — 按账期、分类和商户回看支出，点开图表可以核对对应明细。退款关联原单后，符合所选统计范围的金额会冲减支出。

![Mochi 的日常录入、按日查账与支出复盘界面](docs/assets/readme-workflow.png)

界面使用模拟账本。查看[原尺寸截图与深色主题](docs/SCREENSHOTS.md)。

## 账单和余额如何对应

- **导入**只增加账单记录和统计，账户余额由独立的资金流水维护。
- **金额**以整数分存储和累加，显示时转换成元。
- **备份**支持密码加密。恢复会替换目标设备上本应用的所有账本，操作前请先保留一份现有备份。

完整说明见[使用与数据说明](docs/USAGE.md)和[账务模型](docs/ARCHITECTURE.md)。

## 从源码运行

准备 JDK 17 和 Android SDK 35。在 Android Studio 打开仓库根目录，选择 `app` 的 debug 版本运行。命令行也可以直接构建。

```bash
./gradlew :app:assembleDebug
```

Windows 使用 `.\gradlew.bat :app:assembleDebug`。[开发指南](docs/DEVELOPMENT.md)包含测试、构建产物和签名配置。

## 项目资料

- [功能与边界](docs/FEATURES.md) · [文档索引](docs/README.md) · [变更记录](CHANGELOG.md)
- [参与开发](CONTRIBUTING.md) · [报告安全问题](SECURITY.md)
- [内置字体许可](app/src/main/assets/licenses/NotoSerifCJK-OFL.txt)

[preview]: https://github.com/zerolyx/mochi-android/releases/tag/v3.0.0-preview
