package com.yu4032.olaunchermod

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class GestureBarSettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorOsTheme {
                GestureBarPage(onBack = { finish() })
            }
        }
    }
}

@Composable
private fun GestureBarPage(onBack: () -> Unit) {
    var draft by remember { mutableStateOf(GestureBarConfig.DEFAULT) }
    var loaded by remember { mutableStateOf(false) }
    var dirty by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("正在读取手势条配置…") }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        val current = RootBridge.readGestureBar()
        if (current == null) {
            status = "无法以 Root 读取配置，请先授予 Root 权限。"
            loaded = false
            return@LaunchedEffect
        }
        draft = current
        loaded = true
        status = "支持桌面 Taskbar 手势条与系统界面（SystemUI）手势条；修改后返回桌面即生效。"
    }

    fun update(next: GestureBarConfig) {
        draft = next
        dirty = true
    }

    PageFrame("手势条自定义", "OLauncherMod · 桌面与系统界面底部手势条外观") {
        TextButton(onClick = onBack) { Text("返回网格设置") }

        SettingsSurface("总开关与快捷预设", "启用后生效；若同时需要覆盖系统界面（SystemUI）手势条，请在 LSPosed 中勾选「系统界面」。") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("启用手势条自定义", fontWeight = FontWeight.SemiBold)
                    Text("关闭时完全恢复系统原生手势条行为",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = draft.enabled(),
                    enabled = loaded && !saving,
                    onCheckedChange = {
                        update(GestureBarConfig(
                            it, draft.appAlphaPercent(), draft.homeAlphaPercent(),
                            draft.widthDp(), draft.heightDp(), draft.offsetYDp()
                        ))
                    }
                )
            }

            OutlinedButton(
                enabled = loaded && !saving,
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    update(GestureBarConfig(
                        true, draft.appAlphaPercent(), 0,
                        draft.widthDp(), draft.heightDp(), draft.offsetYDp()
                    ))
                }
            ) { Text("快捷预设：桌面隐藏手势条（桌面透明度 0%）") }
        }

        SettingsSurface("透明度", "设为 0% 时完全隐藏显示，但保留上滑返回与拉出 Dock 手势。") {
            GestureSliderRow(
                title = "桌面透明度",
                subtitle = "停留在桌面时小白条的不透明度",
                valueLabel = "${draft.homeAlphaPercent()}%",
                value = draft.homeAlphaPercent().toFloat(),
                range = 0f..100f,
                enabled = loaded && draft.enabled() && !saving,
                onReset = {
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), 100,
                        draft.widthDp(), draft.heightDp(), draft.offsetYDp()
                    ))
                },
                onValueChange = {
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), it.roundToInt(),
                        draft.widthDp(), draft.heightDp(), draft.offsetYDp()
                    ))
                }
            )
            HorizontalDivider()
            GestureSliderRow(
                title = "应用内透明度",
                subtitle = "打开其他应用时小白条的不透明度",
                valueLabel = "${draft.appAlphaPercent()}%",
                value = draft.appAlphaPercent().toFloat(),
                range = 0f..100f,
                enabled = loaded && draft.enabled() && !saving,
                onReset = {
                    update(GestureBarConfig(
                        draft.enabled(), 100, draft.homeAlphaPercent(),
                        draft.widthDp(), draft.heightDp(), draft.offsetYDp()
                    ))
                },
                onValueChange = {
                    update(GestureBarConfig(
                        draft.enabled(), it.roundToInt(), draft.homeAlphaPercent(),
                        draft.widthDp(), draft.heightDp(), draft.offsetYDp()
                    ))
                }
            )
        }

        SettingsSurface("尺寸与位置", "长度或粗细为 0 时保持系统原生尺寸。") {
            GestureSliderRow(
                title = "手势条长度",
                subtitle = "0 = 系统默认；自定义范围 40–360 dp",
                valueLabel = if (draft.widthDp() == 0) "默认" else "${draft.widthDp()} dp",
                value = draft.widthDp().toFloat(),
                range = 0f..GestureBarConfig.MAX_WIDTH_DP.toFloat(),
                enabled = loaded && draft.enabled() && !saving,
                onReset = {
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), draft.homeAlphaPercent(),
                        0, draft.heightDp(), draft.offsetYDp()
                    ))
                },
                onValueChange = { v ->
                    val raw = v.roundToInt()
                    val clamped = if (raw < GestureBarConfig.MIN_WIDTH_DP / 2) 0
                        else raw.coerceIn(GestureBarConfig.MIN_WIDTH_DP, GestureBarConfig.MAX_WIDTH_DP)
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), draft.homeAlphaPercent(),
                        clamped, draft.heightDp(), draft.offsetYDp()
                    ))
                }
            )
            HorizontalDivider()
            GestureSliderRow(
                title = "手势条粗细",
                subtitle = "0 = 系统默认；自定义范围 1–16 dp",
                valueLabel = if (draft.heightDp() == 0) "默认" else "${draft.heightDp()} dp",
                value = draft.heightDp().toFloat(),
                range = 0f..GestureBarConfig.MAX_HEIGHT_DP.toFloat(),
                enabled = loaded && draft.enabled() && !saving,
                onReset = {
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), draft.homeAlphaPercent(),
                        draft.widthDp(), 0, draft.offsetYDp()
                    ))
                },
                onValueChange = { v ->
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), draft.homeAlphaPercent(),
                        draft.widthDp(), v.roundToInt(), draft.offsetYDp()
                    ))
                }
            )
            HorizontalDivider()
            GestureSliderRow(
                title = "垂直位置偏移",
                subtitle = "正数向下，负数向上（-30～30 dp）",
                valueLabel = "${draft.offsetYDp()} dp",
                value = draft.offsetYDp().toFloat(),
                range = -GestureBarConfig.OFFSET_LIMIT_DP.toFloat()..GestureBarConfig.OFFSET_LIMIT_DP.toFloat(),
                enabled = loaded && draft.enabled() && !saving,
                onReset = {
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), draft.homeAlphaPercent(),
                        draft.widthDp(), draft.heightDp(), 0
                    ))
                },
                onValueChange = { v ->
                    update(GestureBarConfig(
                        draft.enabled(), draft.appAlphaPercent(), draft.homeAlphaPercent(),
                        draft.widthDp(), draft.heightDp(), v.roundToInt()
                    ))
                }
            )
        }

        SettingsSurface("保存与重置", "保存后自动同步至桌面与系统界面配置目录，无需重启系统界面。") {
            OutlinedButton(
                enabled = loaded && !saving,
                modifier = Modifier.fillMaxWidth(),
                onClick = { update(GestureBarConfig.DEFAULT) }
            ) { Text("恢复默认") }

            Button(
                enabled = loaded && dirty && !saving,
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    saving = true
                    val snapshot = draft
                    scope.launch {
                        val ok = RootBridge.saveGestureBar(snapshot)
                        saving = false
                        if (ok) {
                            dirty = false
                            status = "已保存并同步至桌面与系统界面；返回桌面即可看到效果。"
                        } else {
                            status = "保存失败，请检查 Root 授权。"
                        }
                    }
                }
            ) { Text(if (saving) "正在保存…" else "保存并应用") }

            Text(status, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun GestureSliderRow(
    title: String,
    subtitle: String,
    valueLabel: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    enabled: Boolean,
    onReset: () -> Unit,
    onValueChange: (Float) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(valueLabel, fontWeight = FontWeight.Bold)
            TextButton(enabled = enabled, onClick = onReset) { Text("重置") }
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = range,
            enabled = enabled
        )
    }
}
