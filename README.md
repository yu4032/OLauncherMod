# OLauncherMod

面向 ColorOS 17 平板的 LSPosed（API 102）桌面网格与自由布局模块，主要面向使用16:10屏幕的移植包设计。


## 功能

- 配置桌面网格的列、行（横屏语义：4–8 列，3–8 行）。
- 调整工作区边距
- 自定义普通桌面文件夹展开后的目标列数与安全边距（实验功能，按桌面符号识别兼容性，默认关闭）。
- 调整dock几何外观
- 调整指示器位置
- 将问小布替换为其他活动
- 替换图标（可选择图片）
- 调整小白条外观



## 构建

依赖 JDK 17、Android SDK 36、Gradle 8.14.8、AGP 8.11.1，以及 `compileOnly 'io.github.libxposed:api:102.0.0'`：


```bash
gradle assembleDebug
```

构建产物位于 `build/outputs/apk/debug/`，Debug 构建由 Android Gradle Plugin 自动使用开发调试密钥签名，可直接安装测试，不代表正式发布签名。

