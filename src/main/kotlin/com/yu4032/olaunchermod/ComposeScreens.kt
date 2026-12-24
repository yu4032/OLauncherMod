package com.yu4032.olaunchermod

import android.content.Intent
import android.os.Bundle
import android.content.res.Configuration
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private val CanvasColor = Color(0xFFF5F6F8)
private val Accent = Color(0xFF2564D8)

@Composable
internal fun ColorOsTheme(content: @Composable () -> Unit) {
    val scheme = if (isSystemInDarkTheme()) darkColorScheme(
        primary = Color(0xFF9DBBFF),
        background = Color(0xFF131519),
        onBackground = Color(0xFFF5F6F8),
        surface = Color(0xFF22252B),
        onSurface = Color(0xFFF5F6F8),
        surfaceVariant = Color(0xFF30343B)
    ) else lightColorScheme(
        primary = Accent,
        onPrimary = Color.White,
        background = CanvasColor,
        onBackground = Color(0xFF17181B),
        surface = Color.White,
        onSurface = Color(0xFF17181B),
        surfaceVariant = Color(0xFFF0F2F5)
    )
    MaterialTheme(
        colorScheme = scheme,
        shapes = Shapes(
            small = RoundedCornerShape(12.dp),
            medium = RoundedCornerShape(18.dp),
            large = RoundedCornerShape(24.dp)
        ),
        content = content
    )
}

@Composable
internal fun SettingsSurface(title: String, subtitle: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 18.dp)
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(22.dp))
            .padding(horizontal = 18.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        if (subtitle.isNotBlank()) {
            Text(subtitle, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        content()
    }
}

@Composable
internal fun PageFrame(title: String, summary: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(Modifier.fillMaxWidth().padding(start = 22.dp, top = 28.dp, end = 22.dp, bottom = 12.dp)) {
            Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text(summary, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Column(
                modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                content = content
            )
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColorOsTheme {
                GridPage(
                    onOpenMargins = { startActivity(Intent(this, MarginSettingsActivity::class.java)) },
                    onOpenIconFix = { startActivity(Intent(this, IconSettingsActivity::class.java)) },
                    onOpenGestureBar = { startActivity(Intent(this, GestureBarSettingsActivity::class.java)) }
                )
            }
        }
    }
}

@Composable
private fun GridPage(
    onOpenMargins: () -> Unit,
    onOpenIconFix: () -> Unit,
    onOpenGestureBar: () -> Unit
) {
    var columns by rememberSaveable { mutableStateOf("8") }
    var rows by rememberSaveable { mutableStateOf("4") }
    var keepEmpty by rememberSaveable { mutableStateOf(true) }
    var folderEnabled by rememberSaveable { mutableStateOf(false) }
    var folderColumns by rememberSaveable { mutableStateOf("0") }
    var folderEdgeDp by rememberSaveable { mutableStateOf("16") }
    var folderMessage by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("读取桌面设置…") }
    var diagnostics by remember { mutableStateOf("") }
    var saving by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        val saved = RootBridge.readConfig(RootBridge.GRID_FILE).split(Regex("\\s+"))
        if (saved.size >= 2 && saved[0].toIntOrNull() != null && saved[1].toIntOrNull() != null) {
            columns = saved[0]
            rows = saved[1]
            keepEmpty = saved.getOrNull(2) != "0"
            message = "已读取当前横屏网格"
        } else {
            message = "尚无自定义网格配置，显示推荐值"
        }
        val folder = FolderLayoutConfig.fromConfig(RootBridge.readConfig(ModuleConfigStore.FOLDER_LAYOUT_FILE))
        folderEnabled = folder.enabled()
        folderColumns = folder.columns().toString()
        folderEdgeDp = folder.edgeDp().toString()
        diagnostics = RootBridge.status()
    }
    PageFrame("OLauncherMod", "ColorOS 17.5.5 · 自定义桌面网格与工作区布局") {
        SettingsSurface("桌面网格", "横屏参数；竖屏自动交换行列，不改变持久化图标坐标。") {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = columns, onValueChange = { columns = it.filter(Char::isDigit).take(2) },
                    label = { Text("横屏列数") }, singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = rows, onValueChange = { rows = it.filter(Char::isDigit).take(2) },
                    label = { Text("横屏行数") }, singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
            }
            Text("列数 4–8，行数 3–8", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("保留空位", fontWeight = FontWeight.Medium)
                    Text("禁止系统在启动时紧凑重排图标",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = keepEmpty, onCheckedChange = { keepEmpty = it })
            }
            Button(
                enabled = !saving,
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val x = columns.toIntOrNull()
                    val y = rows.toIntOrNull()
                    if (x == null || y == null || x !in 4..8 || y !in 3..8) {
                        message = "网格范围无效：列数 4–8，行数 3–8"
                    } else {
                        saving = true
                        scope.launch {
                            val ok = RootBridge.saveGrid(x, y, keepEmpty)
                            saving = false
                            message = if (ok) "已保存，桌面重新启动后生效。" else "保存失败，检查 Root 授权。"
                            if (ok) diagnostics = RootBridge.status()
                        }
                    }
                }
            ) { Text(if (saving) "正在保存…" else "应用网格并重启桌面") }
            Text(message, style = MaterialTheme.typography.bodySmall)
        }

        SettingsSurface("文件夹布局", "默认关闭以保留原生布局；启用后设置文件夹列数与安全边距。") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("启用自定义文件夹布局", fontWeight = FontWeight.Medium)
                    Text("自动识别桌面布局接口；不兼容时保留原生布局", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = folderEnabled, onCheckedChange = { folderEnabled = it })
            }
            OutlinedTextField(value = folderColumns, onValueChange = { folderColumns = it.filter(Char::isDigit).take(1) },
                label = { Text("目标列数（0 跟随系统，1–8 自定义）") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = folderEdgeDp, onValueChange = { folderEdgeDp = it.filter(Char::isDigit).take(2) },
                label = { Text("安全边距（dp）") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
            Text("安全边距 0–64 dp，默认 16 dp。空间不足时自动减少列数或分页。", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Button(enabled = !saving, modifier = Modifier.fillMaxWidth(), onClick = {
                val cols = folderColumns.toIntOrNull()
                val edge = folderEdgeDp.toIntOrNull()
                if (cols == null || cols !in 0..8 || edge == null || edge !in 0..64) {
                    folderMessage = "参数无效：列数 0–8，安全边距 0–64 dp"
                } else {
                    saving = true
                    scope.launch {
                        val ok = RootBridge.saveFolderLayout(FolderLayoutConfig(folderEnabled, cols, edge))
                        saving = false
                        folderMessage = if (ok) "已保存，桌面重启后生效。" else "保存失败，检查 Root 授权。"
                    }
                }
            }) { Text(if (saving) "正在保存…" else "保存文件夹布局") }
            if (folderMessage.isNotBlank()) Text(folderMessage, style = MaterialTheme.typography.bodySmall)
        }

        SettingsSurface("工作区与 Dock 位置", "横屏、竖屏分别调整工作区边距及 Dock 栏垂直位移，支持滑块、精确输入及重置。") {
            FilledTonalButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onOpenMargins
            ) { Text("进入工作区与 Dock 位置设置") }
        }

        SettingsSurface("指示器快捷入口", "指定点击「问小布」时打开的活动。") {
            IndicatorActivityControls()
        }

        SettingsSurface("图标替换", "将桌面应用图标替换为其他应用图标或自定义图片。") {
            FilledTonalButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onOpenIconFix
            ) { Text("进入图标替换设置") }
        }

        SettingsSurface("手势条自定义", "自定义桌面与系统界面底部手势条透明度、长度、粗细与位置，支持桌面设为 0% 隐藏。") {
            FilledTonalButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onOpenGestureBar
            ) { Text("进入手势条设置") }
        }

        SettingsSurface("运行状态", "模型加载边界与工作区测量报告。") {
            OutlinedButton(
                onClick = { scope.launch { diagnostics = RootBridge.status() } },
                modifier = Modifier.fillMaxWidth()
            ) { Text("刷新运行状态") }
            Text(diagnostics.ifBlank { "尚无状态记录" },
                fontSize = 12.sp,
                lineHeight = 19.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(Modifier.height(26.dp))
    }
}

class MarginSettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ColorOsTheme { MarginPage(onBack = { finish() }) } }
    }
}

@Composable
private fun MarginPage(onBack: () -> Unit) {
    var draft by remember { mutableStateOf(WorkspaceMarginConfig.DEFAULT) }
    var dockDraft by remember { mutableStateOf(DockOffsetConfig.DEFAULT) }
    var indicatorDraft by remember { mutableStateOf(IndicatorOffsetConfig.DEFAULT) }
    val currentOrientation = LocalConfiguration.current.orientation
    var portrait by rememberSaveable {
        mutableStateOf(currentOrientation == Configuration.ORIENTATION_PORTRAIT)
    }
    var loaded by remember { mutableStateOf(false) }
    var dirty by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("正在读取位置设置…") }
    var saving by remember { mutableStateOf(false) }
    var initialLegacyAsymmetric by remember { mutableStateOf(false) }
    var showLegacyConfirm by remember { mutableStateOf(false) }
    var editAxis by remember { mutableIntStateOf(-1) }
    var editDock by remember { mutableStateOf(false) }
    var editIndicator by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val labels = listOf("水平距离偏移", "顶部距离偏移", "底部距离偏移")
    val details = listOf(
        "同时调节工作区左、右两侧的水平距离",
        "从系统原生顶部留白增减，不调整 Dock",
        "从系统原生底部留白增减，不调整 Dock"
    )

    LaunchedEffect(Unit) {
        val raw = RootBridge.readConfigChecked(RootBridge.MARGINS_FILE)
        val rawDock = RootBridge.readConfigChecked(RootBridge.DOCK_FILE)
        val rawIndicator = RootBridge.readConfigChecked(RootBridge.INDICATOR_OFFSET_FILE)
        if (raw == null || rawDock == null || rawIndicator == null) {
            status = "无法以 Root 读取现有配置，已禁止覆盖保存。请先授权后重开设置。"
            loaded = false
            return@LaunchedEffect
        }
        try {
            draft = if (raw.isBlank()) WorkspaceMarginConfig.DEFAULT
                else WorkspaceMarginConfig.parse(raw)
            dockDraft = if (rawDock.isBlank()) DockOffsetConfig.DEFAULT
                else DockOffsetConfig.parse(rawDock)
            indicatorDraft = if (rawIndicator.isBlank()) IndicatorOffsetConfig.DEFAULT
                else IndicatorOffsetConfig.parse(rawIndicator)
            initialLegacyAsymmetric = draft.isLegacyAsymmetric()
            status = if (draft.isLegacy()) "已载入旧版四边距；编辑后转为横竖屏独立设置。"
                else "参数已读取。调节滑块不会立即改动桌面。"
        } catch (error: IllegalArgumentException) {
            draft = WorkspaceMarginConfig.DEFAULT
            dockDraft = DockOffsetConfig.DEFAULT
            indicatorDraft = IndicatorOffsetConfig.DEFAULT
            status = "旧配置无效，未改动文件；需重新确认后保存。"
        }
        loaded = true
    }
    fun update(axis: Int, value: Int) {
        val limited = value.coerceIn(-WorkspaceMarginConfig.LIMIT_DP,
            WorkspaceMarginConfig.LIMIT_DP)
        draft = draft.with(portrait, axis, limited)
        dirty = true
    }
    fun updateDock(value: Int) {
        val limited = value.coerceIn(-DockOffsetConfig.LIMIT_DP, DockOffsetConfig.LIMIT_DP)
        dockDraft = dockDraft.with(portrait, limited)
        dirty = true
    }
    fun updateIndicator(value: Int) {
        val limited = value.coerceIn(-IndicatorOffsetConfig.LIMIT_DP, IndicatorOffsetConfig.LIMIT_DP)
        indicatorDraft = indicatorDraft.with(portrait, limited)
        dirty = true
    }
    fun applyNow() {
        if (!loaded || saving) return
        saving = true
        val snapshot = draft
        val dockSnapshot = dockDraft
        val indicatorSnapshot = indicatorDraft
        scope.launch {
            val ok = RootBridge.saveLayoutAdjustments(snapshot, dockSnapshot, indicatorSnapshot)
            saving = false
            status = if (ok) "设置已保存，桌面将重新启动。" else "保存失败，请检查 Root 授权。"
            if (ok) {
                dirty = false
                initialLegacyAsymmetric = false
            }
        }
    }
    PageFrame("工作区与 Dock 位置", "COUI 风格 Compose 设置 · 横竖屏独立布局") {
        TextButton(onClick = onBack) { Text("返回网格设置") }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()) {
            FilterChip(
                modifier = Modifier.weight(1f),
                selected = !portrait,
                onClick = { portrait = false },
                label = { Text("横屏布局") }
            )
            FilterChip(
                modifier = Modifier.weight(1f),
                selected = portrait,
                onClick = { portrait = true },
                label = { Text("竖屏布局") }
            )
        }
        DockGeometrySettings(portrait)
        DockStyleSettings(portrait)
        SettingsSurface("工作区边距", "单位 dp · -600～600。0 为系统原始距离；上下值按当前屏幕剩余空间适配。") {
            for (axis in 0..2) {
                val value = draft.get(portrait, axis)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(labels[axis], fontWeight = FontWeight.SemiBold)
                            Text(details[axis], fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        TextButton(onClick = { editAxis = axis }) {
                            Text("$value dp", fontWeight = FontWeight.Bold)
                        }
                    }
                    Slider(
                        value = value.toFloat(),
                        onValueChange = { update(axis, it.roundToInt()) },
                        valueRange = -600f..600f
                    )
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()) {
                        TextButton(onClick = { update(axis, 0) }) { Text("重置") }
                        OutlinedButton(onClick = { update(axis, value - 1) }) { Text("−") }
                        Spacer(Modifier.width(8.dp))
                        OutlinedButton(onClick = { update(axis, value + 1) }) { Text("+") }
                    }
                }
                if (axis < 2) HorizontalDivider()
            }
        }
        val dockValue = dockDraft.get(portrait)
        val dockDirection = when {
            dockValue == 0 -> "当前：系统默认位置"
            dockValue > 0 -> "当前：向下偏移 $dockValue dp（正值下移、负值上移）"
            else -> "当前：向上偏移 ${-dockValue} dp（正值下移、负值上移）"
        }
        SettingsSurface("Dock 栏垂直位移", "单位 dp · -300～300。竖屏上移时会自动适配页面指示器与图标高度。") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("垂直位移", fontWeight = FontWeight.SemiBold)
                        Text(dockDirection, fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TextButton(onClick = { editDock = true }) {
                        Text("$dockValue dp", fontWeight = FontWeight.Bold)
                    }
                }
                Slider(
                    value = dockValue.toFloat(),
                    onValueChange = { updateDock(it.roundToInt()) },
                    valueRange = -DockOffsetConfig.LIMIT_DP.toFloat()..DockOffsetConfig.LIMIT_DP.toFloat()
                )
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()) {
                    TextButton(onClick = { updateDock(0) }) { Text("重置") }
                    OutlinedButton(onClick = { updateDock(dockValue - 1) }) { Text("−") }
                    Spacer(Modifier.width(8.dp))
                    OutlinedButton(onClick = { updateDock(dockValue + 1) }) { Text("+") }
                }
            }
        }
        val indicatorValue = indicatorDraft.get(portrait)
        val indicatorDirection = when {
            indicatorValue == 0 -> "当前：系统默认位置"
            indicatorValue > 0 -> "当前：向下偏移 $indicatorValue dp（正值下移、负值上移）"
            else -> "当前：向上偏移 ${-indicatorValue} dp（正值下移、负值上移）"
        }
        SettingsSurface("页面指示器高度偏移", "单位 dp · -300～300。独立调整桌面翻页指示点的垂直高度。") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("垂直位移", fontWeight = FontWeight.SemiBold)
                        Text(indicatorDirection, fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TextButton(onClick = { editIndicator = true }) {
                        Text("$indicatorValue dp", fontWeight = FontWeight.Bold)
                    }
                }
                Slider(
                    value = indicatorValue.toFloat(),
                    onValueChange = { updateIndicator(it.roundToInt()) },
                    valueRange = -IndicatorOffsetConfig.LIMIT_DP.toFloat()..IndicatorOffsetConfig.LIMIT_DP.toFloat()
                )
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()) {
                    TextButton(onClick = { updateIndicator(0) }) { Text("重置") }
                    OutlinedButton(onClick = { updateIndicator(indicatorValue - 1) }) { Text("−") }
                    Spacer(Modifier.width(8.dp))
                    OutlinedButton(onClick = { updateIndicator(indicatorValue + 1) }) { Text("+") }
                }
            }
        }
        SettingsSurface("重置与应用", "修改会先保留在本页面；保存时才写入配置并重启桌面。") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(modifier = Modifier.weight(1f),
                    onClick = {
                        draft = draft.resetOrientation(portrait)
                        dockDraft = dockDraft.resetOrientation(portrait)
                        indicatorDraft = indicatorDraft.resetOrientation(portrait)
                        dirty = true
                    }) { Text("重置当前方向") }
                OutlinedButton(modifier = Modifier.weight(1f),
                    onClick = {
                        draft = WorkspaceMarginConfig.DEFAULT
                        dockDraft = DockOffsetConfig.DEFAULT
                        indicatorDraft = IndicatorOffsetConfig.DEFAULT
                        dirty = true
                    }) { Text("全部恢复默认") }
            }
            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = loaded && dirty && !saving,
                onClick = {
                    if (initialLegacyAsymmetric && !draft.isLegacy()) {
                        showLegacyConfirm = true
                    } else applyNow()
                }
            ) {
                Text(if (saving) "正在保存…" else "应用位置并重启桌面")
            }
            Text(status, fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(Modifier.height(28.dp))
    }

    if (editAxis in 0..2) {
        val selected = editAxis
        var valueText by remember(selected, portrait) {
            mutableStateOf(draft.get(portrait, selected).toString())
        }
        val parsed = valueText.toIntOrNull()
        AlertDialog(
            onDismissRequest = { editAxis = -1 },
            title = { Text(labels[selected]) },
            text = {
                OutlinedTextField(
                    value = valueText, onValueChange = { valueText = it },
                    label = { Text("输入 -600～600 dp") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    enabled = parsed != null && parsed in -600..600,
                    onClick = {
                        update(selected, parsed!!)
                        editAxis = -1
                    }
                ) { Text("确定") }
            },
            dismissButton = {
                TextButton(onClick = { editAxis = -1 }) { Text("取消") }
            }
        )
    }
    if (editDock) {
        var valueText by remember(portrait) {
            mutableStateOf(dockDraft.get(portrait).toString())
        }
        val parsed = valueText.toIntOrNull()
        AlertDialog(
            onDismissRequest = { editDock = false },
            title = { Text("Dock 栏垂直位移") },
            text = {
                OutlinedTextField(
                    value = valueText, onValueChange = { valueText = it },
                    label = { Text("输入 -300～300 dp（正数下移，负数上移）") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    enabled = parsed != null && parsed in -DockOffsetConfig.LIMIT_DP..DockOffsetConfig.LIMIT_DP,
                    onClick = {
                        updateDock(parsed!!)
                        editDock = false
                    }
                ) { Text("确定") }
            },
            dismissButton = {
                TextButton(onClick = { editDock = false }) { Text("取消") }
            }
        )
    }
    if (editIndicator) {
        var valueText by remember(portrait) {
            mutableStateOf(indicatorDraft.get(portrait).toString())
        }
        val parsed = valueText.toIntOrNull()
        AlertDialog(
            onDismissRequest = { editIndicator = false },
            title = { Text("页面指示器高度偏移") },
            text = {
                OutlinedTextField(
                    value = valueText, onValueChange = { valueText = it },
                    label = { Text("输入 -300～300 dp（正数下移，负数上移）") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    enabled = parsed != null && parsed in -IndicatorOffsetConfig.LIMIT_DP..IndicatorOffsetConfig.LIMIT_DP,
                    onClick = {
                        updateIndicator(parsed!!)
                        editIndicator = false
                    }
                ) { Text("确定") }
            },
            dismissButton = {
                TextButton(onClick = { editIndicator = false }) { Text("取消") }
            }
        )
    }
    if (showLegacyConfirm) {
        AlertDialog(
            onDismissRequest = { showLegacyConfirm = false },
            title = { Text("旧版左右边距不同") },
            text = { Text("旧版的左右边距不对称。新版使用对称的水平距离，"
                    + "首次保存会以旧值平均数作为默认。继续保存吗？") },
            confirmButton = {
                TextButton(onClick = {
                    showLegacyConfirm = false
                    applyNow()
                }) { Text("继续保存") }
            },
            dismissButton = {
                TextButton(onClick = { showLegacyConfirm = false }) { Text("取消") }
            }
        )
    }
}

@Composable
private fun DockGeometrySettings(portrait: Boolean) {
    var saved by remember { mutableStateOf<DockGeometry?>(null) }
    var draft by remember { mutableStateOf(DockGeometry.DEFAULT) }
    var saving by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("正在读取 Dock 设置…") }
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        val raw = RootBridge.readConfigChecked(RootBridge.DOCK_GEOMETRY_FILE)
        if (raw == null) {
            status = "无法读取配置，请检查 Root 授权。"
        } else {
            val parsed = runCatching { DockGeometry.parse(raw) }.getOrNull()
            if (parsed != null) {
                saved = parsed
                draft = parsed
            }
            status = if (parsed == null) "配置格式无效，未覆盖。" else ""
        }
    }
    val editable = saved != null && !saving
    val widthLimit = DockGeometry.LIMIT
    val heightLimit = DockGeometry.HEIGHT_LIMIT
    SettingsSurface("Dock 外观", "iOS 风格超椭圆 · 仅调整桌面底板，横竖屏独立。") {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("使用超椭圆底板", modifier = Modifier.weight(1f))
            Switch(checked = draft.enabled(), enabled = editable,
                onCheckedChange = { draft = draft.withEnabled(it) })
        }
        val width = draft.width(portrait)
        val height = draft.height(portrait)
        DockDimension("宽度偏移", width, -widthLimit, widthLimit, editable && draft.enabled()) {
            draft = draft.withSize(portrait, it, height)
        }
        DockDimension("高度偏移", height, -widthLimit, heightLimit, editable && draft.enabled()) {
            draft = draft.withSize(portrait, width, it)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(enabled = editable && (width != 0 || height != 0),
                onClick = { draft = draft.withSize(portrait, 0, 0) }) { Text("重置当前方向") }
            Button(enabled = editable && saved != draft, onClick = {
                val snapshot = draft
                saving = true
                scope.launch {
                    val ok = RootBridge.saveDockGeometry(snapshot)
                    if (ok) saved = snapshot
                    status = if (ok) "已保存，桌面重新启动后生效。" else "保存或重启桌面失败。"
                    saving = false
                }
            }) { Text(if (saving) "正在保存…" else "应用 Dock") }
        }
        if (status.isNotEmpty()) Text(status, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun DockDimension(label: String, value: Int, minLimit: Int, maxLimit: Int, enabled: Boolean,
    onChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("$label：$value dp", modifier = Modifier.weight(1f))
        TextButton(enabled = enabled && value > minLimit, onClick = { onChange(value - 1) }) { Text("−") }
        TextButton(enabled = enabled && value < maxLimit, onClick = { onChange(value + 1) }) { Text("+") }
    }
    Slider(value = value.toFloat(), onValueChange = { onChange(it.roundToInt()) },
        valueRange = minLimit.toFloat()..maxLimit.toFloat(), enabled = enabled)
}

@Composable
private fun DockStyleSettings(portrait: Boolean) {
    var saved by remember { mutableStateOf<DockStyleConfig?>(null) }
    var draft by remember { mutableStateOf(DockStyleConfig.DEFAULT) }
    var saving by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("正在读取间距与分隔符配置…") }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        val current = RootBridge.readDockStyle()
        if (current == null) {
            status = "无法读取配置，请检查 Root 授权。"
        } else {
            saved = current
            draft = current
            status = ""
        }
    }

    val editable = saved != null && !saving
    val spacing = draft.spacingDp(portrait)
    val argb = draft.dividerColorArgb()
    val alpha = (argb ushr 24) and 0xFF
    val red = (argb ushr 16) and 0xFF
    val green = (argb ushr 8) and 0xFF
    val blue = argb and 0xFF

    fun withArgb(a: Int = alpha, r: Int = red, g: Int = green, b: Int = blue) {
        val color = ((a and 0xFF) shl 24) or ((r and 0xFF) shl 16) or ((g and 0xFF) shl 8) or (b and 0xFF)
        draft = DockStyleConfig(
            draft.landscapeSpacingDp(), draft.portraitSpacingDp(),
            draft.dividerEnabled(), draft.dividerWidthDp(),
            draft.dividerHeightPercent(), draft.dividerOffsetYDp(),
            draft.dividerCustomColor(), color
        )
    }

    SettingsSurface("Dock 图标间距与分隔符", "横竖屏独立调整图标间距，自定义分隔符粗细、高度、位置与颜色（桌面与应用内 Dock 同步）。") {
        DockDimension("图标间距偏移", spacing,
            DockStyleConfig.MIN_SPACING_DP, DockStyleConfig.MAX_SPACING_DP, editable) {
            draft = draft.withSpacing(portrait, it)
        }
        HorizontalDivider()
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("显示分隔符", modifier = Modifier.weight(1f))
            Switch(
                checked = draft.dividerEnabled(),
                enabled = editable,
                onCheckedChange = {
                    draft = DockStyleConfig(
                        draft.landscapeSpacingDp(), draft.portraitSpacingDp(),
                        it, draft.dividerWidthDp(), draft.dividerHeightPercent(),
                        draft.dividerOffsetYDp(), draft.dividerCustomColor(), draft.dividerColorArgb()
                    )
                }
            )
        }
        if (draft.dividerEnabled()) {
            DockDimension("分隔符粗细（0=默认）", draft.dividerWidthDp(),
                0, DockStyleConfig.MAX_DIVIDER_WIDTH_DP, editable) {
                draft = DockStyleConfig(
                    draft.landscapeSpacingDp(), draft.portraitSpacingDp(),
                    draft.dividerEnabled(), it, draft.dividerHeightPercent(),
                    draft.dividerOffsetYDp(), draft.dividerCustomColor(), draft.dividerColorArgb()
                )
            }
            DockDimension("分隔符高度比例（%）", draft.dividerHeightPercent(),
                DockStyleConfig.MIN_DIVIDER_HEIGHT_PERCENT, DockStyleConfig.MAX_DIVIDER_HEIGHT_PERCENT, editable) {
                draft = DockStyleConfig(
                    draft.landscapeSpacingDp(), draft.portraitSpacingDp(),
                    draft.dividerEnabled(), draft.dividerWidthDp(), it,
                    draft.dividerOffsetYDp(), draft.dividerCustomColor(), draft.dividerColorArgb()
                )
            }
            DockDimension("分隔符垂直偏移", draft.dividerOffsetYDp(),
                -DockStyleConfig.MAX_DIVIDER_OFFSET_Y_DP, DockStyleConfig.MAX_DIVIDER_OFFSET_Y_DP, editable) {
                draft = DockStyleConfig(
                    draft.landscapeSpacingDp(), draft.portraitSpacingDp(),
                    draft.dividerEnabled(), draft.dividerWidthDp(), draft.dividerHeightPercent(),
                    it, draft.dividerCustomColor(), draft.dividerColorArgb()
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("自定义分隔符颜色", modifier = Modifier.weight(1f))
                Switch(
                    checked = draft.dividerCustomColor(),
                    enabled = editable,
                    onCheckedChange = {
                        draft = DockStyleConfig(
                            draft.landscapeSpacingDp(), draft.portraitSpacingDp(),
                            draft.dividerEnabled(), draft.dividerWidthDp(), draft.dividerHeightPercent(),
                            draft.dividerOffsetYDp(), it, draft.dividerColorArgb()
                        )
                    }
                )
            }
            if (draft.dividerCustomColor()) {
                DockColorChannel("红 R", red, editable) { withArgb(r = it) }
                DockColorChannel("绿 G", green, editable) { withArgb(g = it) }
                DockColorChannel("蓝 B", blue, editable) { withArgb(b = it) }
                DockColorChannel("透明度 A", alpha, editable) { withArgb(a = it) }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                enabled = editable && draft != DockStyleConfig.DEFAULT,
                onClick = { draft = DockStyleConfig.DEFAULT }
            ) { Text("恢复默认") }
            Button(
                enabled = editable && saved != draft,
                modifier = Modifier.weight(1f),
                onClick = {
                    val snapshot = draft
                    saving = true
                    scope.launch {
                        val ok = RootBridge.saveDockStyle(snapshot)
                        if (ok) saved = snapshot
                        status = if (ok) "已保存，桌面重新启动后生效。" else "保存或重启桌面失败。"
                        saving = false
                    }
                }
            ) { Text(if (saving) "正在保存…" else "应用间距与分隔符") }
        }
        if (status.isNotEmpty()) Text(status, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun DockColorChannel(label: String, value: Int, enabled: Boolean, onChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("$label：$value", modifier = Modifier.weight(1f), fontSize = 12.sp)
    }
    Slider(value = value.toFloat(), onValueChange = { onChange(it.roundToInt()) },
        valueRange = 0f..255f, enabled = enabled)
}
