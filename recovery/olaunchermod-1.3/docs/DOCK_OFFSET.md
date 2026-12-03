# Dock 位置调整实现

Dock 调整发生在桌面进程内，由 LSPosed 模块 Hook ColorOS 桌面的 Hotseat 参数计算，不直接修改系统框架。

## 配置模型

`DockOffsetConfig` 分别保存横屏和竖屏偏移，单位 dp。核心计算：

```java
int deltaPx = Math.round(offsetDp * density);
int candidate = nativeBottomPx - deltaPx;
int minBottom = -Math.round(dockHeightPx > 0 ? dockHeightPx * 0.5f : 60.0f * density);
int maxBottom = containerHeightPx > 0
    ? Math.max(nativeBottomPx, Math.round(containerHeightPx * 0.45f))
    : Integer.MAX_VALUE;
return Math.max(minBottom, Math.min(maxBottom, candidate));
```

## Hook 入口

```java
Class<?> deviceProfile = Class.forName("com.android.launcher3.DeviceProfile", false, loader);
Field hotseatParamField = deviceProfile.getDeclaredField("mHotseatParam");
Class<?> hotseatParamClass = hotseatParamField.getType();
Method computeBottomMargin = HookSymbols.method(
    hotseatParamClass, "e", Integer.TYPE, false, true, Boolean.TYPE
);
```

拦截 `computeBottomMargin` 后先调用原始实现取得 `nativeBottom`，再根据当前横竖屏配置返回调整后的底部边距。模块同时 Hook `TaskbarUtils.getTaskbarWindowSpecHeight`，在 Dock 向下移动时扩展任务栏窗口，避免裁剪。

## 当前设备状态

```text
launcher_dock_offset: 12 0
native_bottom_px=82
actual_bottom_px=44
```
