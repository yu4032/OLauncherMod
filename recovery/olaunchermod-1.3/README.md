# OLauncherMod 1.3 恢复源码

本目录从本机已安装的 `OLauncherMod 1.3`（versionCode 4，包名 `com.yu4032.olaunchermod`）恢复，包含网格、工作区边距、Dock 位置、页面指示器应用绑定和图标替换等自定义功能。

## 来源与完整性

- 来源 APK SHA-256：`5dc04281c64aad4e1cbd1712e9c615a79d6d91732fc049be893d6ebe0b660bd1`
- 原始工程未找到，本目录是 JADX 反编译恢复的 **Java 参考源码**，不是原始 Kotlin 工程。
- 当前不能直接视为可构建工程；Compose 生成的类、合成 Lambda 和部分方法仍需人工整理。
- 已知以下方法反编译不完整：
  - `LauncherModule.preserveExpansion`
  - `ComposeScreensKt.MarginPage`
  - `IconReplacementScreensKt.IconReplacementPage`
  - `IconReplacementScreensKt.buildRuleRows`
- `res/` 与 `AndroidManifest.xml` 来自同一 APK 的 apktool 解码结果。

## 主要文件

- `olaunchermod/LauncherModule.java`：LSPosed Hook 主入口及桌面布局调整。
- `olaunchermod/DockOffsetConfig.java`：横竖屏独立的 Dock 垂直偏移。
- `olaunchermod/ModuleConfigStore.java`：本地配置文件路径。
- `olaunchermod/RootBridge.java`：Root 配置读写桥接。
- `olaunchermod/WorkspaceMarginConfig.java`：工作区边距配置。
- `olaunchermod/IconReplacementHooks.java`：图标替换 Hook。

## Dock 位置配置

配置路径：

```text
/storage/emulated/0/Android/data/com.android.launcher/files/launcher_dock_offset
```

格式：

```text
<横屏偏移dp> <竖屏偏移dp>
```

正数向上移动，负数向下移动，允许范围 `-300..300 dp`。当前设备值为 `12 0`。

实现通过 Hook `DeviceProfile.mHotseatParam` 的底部边距计算方法调整 Dock，并对任务栏窗口高度做配套保护。详见 `docs/DOCK_OFFSET.md`。
