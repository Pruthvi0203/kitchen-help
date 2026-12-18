package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameMillis
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.HeatLevel
import com.example.model.SkillDiagramType
import com.example.model.StepVisualType
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun MotionStepPlayer(
    visualType: StepVisualType,
    heatLevel: HeatLevel,
    caption: String,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    var isPlaying by remember(visualType) { mutableStateOf(true) }
    var isSlowMo by remember { mutableStateOf(false) }
    var progress by remember(visualType) { mutableFloatStateOf(0f) }

    LaunchedEffect(visualType, isPlaying, isSlowMo) {
        if (!isPlaying) return@LaunchedEffect
        var lastTime = withFrameMillis { it }
        while (true) {
            val now = withFrameMillis { it }
            val dt = (now - lastTime).coerceIn(0L, 100L)
            lastTime = now
            val cycleMs = if (isSlowMo) 7600f else 3800f
            progress = (progress + dt / cycleMs) % 1f
        }
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (compact) Modifier.height(112.dp) else Modifier.aspectRatio(16f / 10f)),
        shape = RoundedCornerShape(if (compact) 16.dp else 24.dp),
        color = Color(0xFF1F1916),
        shadowElevation = if (compact) 1.dp else 4.dp
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Studio kitchen surface backdrop
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF28201B),
                                Color(0xFF1C1613)
                            )
                        )
                    )
            )

            // 60fps Culinary Action Canvas
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = if (compact) 4.dp else 44.dp, top = if (compact) 4.dp else 28.dp)
            ) {
                drawStepScene(
                    visualType = visualType,
                    heatLevel = heatLevel,
                    p = progress
                )
            }

            if (!compact) {
                // Top Overlay Controls
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color.Black.copy(alpha = 0.55f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(if (isPlaying) Color(0xFFE96B42) else Color.Gray)
                            )
                            Text(
                                text = visualBadgeLabel(visualType),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (isSlowMo) Color(0xFFC85A32) else Color.Black.copy(alpha = 0.55f),
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { isSlowMo = !isSlowMo }
                            .testTag("visual_slowmo_toggle")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.SlowMotionVideo,
                                contentDescription = "Toggle slow motion",
                                tint = Color.White,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (isSlowMo) "0.5x Slow" else "1x Speed",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }

                // Bottom Video Scrubber & Play/Pause Bar
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.78f))
                            )
                        )
                        .padding(start = 6.dp, end = 14.dp, top = 8.dp, bottom = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(
                            onClick = { isPlaying = !isPlaying },
                            modifier = Modifier.testTag("visual_play_pause_button")
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = if (isPlaying) "Pause visual" else "Play visual",
                                tint = Color.White
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = caption,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.92f),
                                maxLines = 1
                            )
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = Color(0xFFF08A65),
                                trackColor = Color.White.copy(alpha = 0.25f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SkillMotionPlayer(
    diagramType: SkillDiagramType,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    var isPlaying by remember(diagramType) { mutableStateOf(true) }
    var isSlowMo by remember { mutableStateOf(false) }
    var progress by remember(diagramType) { mutableFloatStateOf(0f) }
    var interactiveHeatIdx by remember { mutableIntStateOf(1) }
    var interactiveFlavorIdx by remember { mutableIntStateOf(0) }

    LaunchedEffect(diagramType, isPlaying, isSlowMo) {
        if (!isPlaying) return@LaunchedEffect
        var lastTime = withFrameMillis { it }
        while (true) {
            val now = withFrameMillis { it }
            val dt = (now - lastTime).coerceIn(0L, 100L)
            lastTime = now
            val cycleMs = if (isSlowMo) 7200f else 3600f
            progress = (progress + dt / cycleMs) % 1f
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .then(if (compact) Modifier.height(126.dp) else Modifier.aspectRatio(16f / 10f)),
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFF1F1916)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            top = if (compact) 8.dp else 30.dp,
                            bottom = if (compact) 8.dp else 44.dp
                        )
                ) {
                    drawSkillScene(
                        diagramType = diagramType,
                        p = progress,
                        interactiveHeatIdx = interactiveHeatIdx,
                        interactiveFlavorIdx = interactiveFlavorIdx
                    )
                }

                if (!compact) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color.Black.copy(alpha = 0.55f)
                        ) {
                            Text(
                                text = "TECHNIQUE VISUAL",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isSlowMo) Color(0xFFC85A32) else Color.Black.copy(alpha = 0.55f),
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { isSlowMo = !isSlowMo }
                        ) {
                            Text(
                                text = if (isSlowMo) "0.5x Slow" else "1x Speed",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .background(Color.Black.copy(alpha = 0.5f))
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { isPlaying = !isPlaying }) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = if (isPlaying) "Pause demo" else "Play demo",
                                tint = Color.White
                            )
                        }
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 10.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(50)),
                            color = Color(0xFF8EC59B),
                            trackColor = Color.White.copy(alpha = 0.25f)
                        )
                    }
                }
            }
        }

        // Interactive Demo Controls for Heat & Flavor lessons
        if (!compact && diagramType == SkillDiagramType.HEAT_SPECTRUM) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("Low", "Med-Low", "Med-High", "High").forEachIndexed { idx, label ->
                    val active = interactiveHeatIdx == idx
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { interactiveHeatIdx = idx }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        if (!compact && diagramType == SkillDiagramType.FLAVOR_BALANCE) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("Flat? +Salt", "Heavy? +Lemon", "Too Salty? +Fat").forEachIndexed { idx, label ->
                    val active = interactiveFlavorIdx == idx
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (active) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { interactiveFlavorIdx = idx }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (active) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun visualBadgeLabel(type: StepVisualType): String = when (type) {
    StepVisualType.WHISK_EGGS -> "BOWL · WHISK SMOOTH"
    StepVisualType.MELT_BUTTER -> "SKILLET · GENTLE FOAM"
    StepVisualType.FOLD_CURDS -> "SKILLET · SLOW FOLDS"
    StepVisualType.CARRYOVER_REST -> "OFF HEAT · PLATE UP"
    StepVisualType.BOIL_WATER_SLICE -> "POT & BOARD · CLAW SLICE"
    StepVisualType.BOIL_PASTA -> "POT · ROLLING BOIL"
    StepVisualType.TOAST_GARLIC -> "SKILLET · PALE GOLDEN"
    StepVisualType.EMULSIFY_SAUCE -> "SKILLET · GLOSSY TOSS"
    StepVisualType.PREP_CHICKEN_SAUCE -> "PREP · MIX & PAT DRY"
    StepVisualType.SEAR_CHICKEN -> "SKILLET · UNTOUCHED SEAR"
    StepVisualType.STEAM_BROCCOLI -> "SKILLET · EMERALD STEAM"
    StepVisualType.GLAZE_BUBBLE -> "SKILLET · STICKY GLAZE"
    StepVisualType.WARM_RICE -> "BOWL · STEAMY RICE"
    StepVisualType.OIL_SHIMMER_TEST -> "SKILLET · SHIMMER TEST"
    StepVisualType.LACY_FRIED_EGG -> "SKILLET · LACY EDGES"
    StepVisualType.ROAST_POTATOES -> "OVEN 400°F · CUT-SIDE DOWN"
    StepVisualType.PREP_SALMON -> "PREP · OIL & LEMON"
    StepVisualType.ROAST_TOGETHER -> "OVEN 400°F · FLAKE TEST"
    StepVisualType.SIMMER_SOUP -> "SAUCEPAN · LAZY SIMMER"
    StepVisualType.TOAST_GRILLED_CHEESE -> "SKILLET · GOLDEN MELT"
    StepVisualType.GARNISH_SERVE -> "OFF HEAT · FRESH BASIL"
}

private fun DrawScope.drawBurnerGlow(heatLevel: HeatLevel, cx: Float, y: Float, radius: Float, p: Float) {
    val intensity = when (heatLevel) {
        HeatLevel.NONE -> 0f
        HeatLevel.LOW -> 0.35f
        HeatLevel.MEDIUM_LOW -> 0.5f
        HeatLevel.MEDIUM -> 0.68f
        HeatLevel.MEDIUM_HIGH -> 0.85f
        HeatLevel.HIGH, HeatLevel.OVEN_400 -> 1f
    }
    if (intensity <= 0f) return
    val pulse = 0.85f + 0.15f * sin(p * 2 * PI).toFloat()
    val flameCount = (3 + (intensity * 5)).toInt()
    for (i in 0 until flameCount) {
        val frac = (i.toFloat() / (flameCount - 1).coerceAtLeast(1)) - 0.5f
        val fx = cx + frac * radius * 1.4f
        val fh = (10f + 16f * intensity) * pulse
        drawOval(
            color = Color(0xFFFF7A2F).copy(alpha = 0.7f * intensity),
            topLeft = Offset(fx - 7f, y - fh * 0.6f),
            size = Size(14f, fh)
        )
        drawOval(
            color = Color(0xFF56B4FF).copy(alpha = 0.75f),
            topLeft = Offset(fx - 4f, y - fh * 0.25f),
            size = Size(8f, fh * 0.5f)
        )
    }
}

private fun DrawScope.drawSkillet(cx: Float, cy: Float, r: Float) {
    // Handle
    drawRoundRect(
        color = Color(0xFF3E3531),
        topLeft = Offset(cx + r * 0.82f, cy - r * 0.12f),
        size = Size(r * 0.88f, r * 0.22f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    // Outer cast-iron rim
    drawOval(
        color = Color(0xFF473E3A),
        topLeft = Offset(cx - r * 1.05f, cy - r * 0.52f),
        size = Size(r * 2.1f, r * 1.04f)
    )
    // Cooking surface
    drawOval(
        color = Color(0xFF2B2421),
        topLeft = Offset(cx - r * 0.92f, cy - r * 0.43f),
        size = Size(r * 1.84f, r * 0.86f)
    )
}

private fun DrawScope.drawSteamWisps(cx: Float, baseY: Float, spread: Float, p: Float, count: Int = 3) {
    for (i in 0 until count) {
        val phase = (p + i * 0.33f) % 1f
        val x = cx + (i - (count - 1) / 2f) * spread + sin(phase * 2 * PI).toFloat() * 8f
        val y = baseY - phase * 42f
        val alpha = (1f - phase) * 0.55f
        drawCircle(
            color = Color.White.copy(alpha = alpha),
            radius = 6f + phase * 7f,
            center = Offset(x, y)
        )
    }
}

private fun DrawScope.drawStepScene(visualType: StepVisualType, heatLevel: HeatLevel, p: Float) {
    val cx = size.width * 0.5f
    val cy = size.height * 0.56f
    val r = minOf(size.width, size.height) * 0.36f
    val angle = p * 2f * PI.toFloat()

    when (visualType) {
        StepVisualType.WHISK_EGGS -> {
            // Mixing bowl
            drawOval(
                color = Color(0xFFEBE3D8),
                topLeft = Offset(cx - r * 1.0f, cy - r * 0.55f),
                size = Size(r * 2.0f, r * 1.1f)
            )
            // Egg liquid blending from pale streaky yellow to rich uniform gold
            drawOval(
                color = Color(0xFFF6C445),
                topLeft = Offset(cx - r * 0.84f, cy - r * 0.42f),
                size = Size(r * 1.68f, r * 0.84f)
            )
            // Orbiting frothy bubbles
            for (i in 0..5) {
                val a = angle + i * 1.05f
                drawCircle(
                    color = Color(0xFFFFF0A8).copy(alpha = 0.75f),
                    radius = 5f,
                    center = Offset(cx + cos(a) * r * 0.48f, cy + sin(a) * r * 0.22f)
                )
            }
            // Animated Whisk orbiting bowl
            val wx = cx + cos(angle * 2f) * r * 0.32f
            val wy = cy + sin(angle * 2f) * r * 0.14f
            drawLine(
                color = Color(0xFFB5ABA0),
                start = Offset(wx + 24f, wy - r * 0.85f),
                end = Offset(wx, wy),
                strokeWidth = 8f,
                cap = StrokeCap.Round
            )
            drawOval(
                color = Color(0xFFDCD6CE),
                topLeft = Offset(wx - 14f, wy - 20f),
                size = Size(28f, 26f),
                style = Stroke(width = 4f)
            )
        }

        StepVisualType.MELT_BUTTER -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Expanding golden butter pool + shrinking solid pat
            val melt = 0.35f + 0.65f * ((sin(angle - PI / 2).toFloat() + 1f) * 0.5f)
            drawOval(
                color = Color(0xFFF4CE5C).copy(alpha = 0.85f),
                topLeft = Offset(cx - r * 0.55f * melt, cy - r * 0.22f * melt),
                size = Size(r * 1.1f * melt, r * 0.44f * melt)
            )
            val patSize = r * (0.34f - 0.16f * melt)
            drawRoundRect(
                color = Color(0xFFFFE47A),
                topLeft = Offset(cx - patSize * 0.5f + sin(angle) * 14f, cy - patSize * 0.5f),
                size = Size(patSize, patSize * 0.8f),
                cornerRadius = CornerRadius(6f, 6f)
            )
            drawSteamWisps(cx, cy - r * 0.35f, r * 0.45f, p, 2)
        }

        StepVisualType.FOLD_CURDS -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Soft pillowy egg curds
            for (i in 0..4) {
                val ox = (i - 2) * r * 0.24f + sin(angle + i) * 6f
                val oy = (if (i % 2 == 0) -0.1f else 0.1f) * r
                drawOval(
                    color = Color(0xFFF9CF58),
                    topLeft = Offset(cx + ox - r * 0.22f, cy + oy - r * 0.14f),
                    size = Size(r * 0.44f, r * 0.28f)
                )
            }
            // Sweeping silicone spatula
            val sweepX = cx + sin(angle) * r * 0.45f
            drawLine(
                color = Color(0xFF7B858C),
                start = Offset(sweepX + r * 0.35f, cy - r * 0.72f),
                end = Offset(sweepX, cy - 4f),
                strokeWidth = 7f,
                cap = StrokeCap.Round
            )
            drawRoundRect(
                color = Color(0xFFC85A32),
                topLeft = Offset(sweepX - 18f, cy - 12f),
                size = Size(36f, 22f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }

        StepVisualType.CARRYOVER_REST -> {
            // Warm ceramic plate with toast + golden eggs + falling chives
            drawCircle(color = Color(0xFFF4EDE3), radius = r * 0.96f, center = Offset(cx, cy))
            drawRoundRect(
                color = Color(0xFFC98B4B),
                topLeft = Offset(cx - r * 0.55f, cy - r * 0.38f),
                size = Size(r * 1.1f, r * 0.78f),
                cornerRadius = CornerRadius(18f, 18f)
            )
            drawOval(
                color = Color(0xFFF9CC4C),
                topLeft = Offset(cx - r * 0.42f, cy - r * 0.25f),
                size = Size(r * 0.84f, r * 0.52f)
            )
            // Garnish falling
            for (i in 0..4) {
                val drop = ((p + i * 0.2f) % 1f)
                val gx = cx + (i - 2) * 20f
                val gy = cy - r * 0.65f + drop * r * 0.58f
                drawRoundRect(
                    color = Color(0xFF5E9C59),
                    topLeft = Offset(gx, gy),
                    size = Size(10f, 5f),
                    cornerRadius = CornerRadius(3f, 3f)
                )
            }
        }

        StepVisualType.BOIL_WATER_SLICE -> {
            // Left: Pot heating up; Right: Knife rocking over garlic
            val potX = cx - r * 0.62f
            drawBurnerGlow(HeatLevel.HIGH, potX, cy + r * 0.55f, r * 0.55f, p)
            drawRoundRect(
                color = Color(0xFF7B8187),
                topLeft = Offset(potX - r * 0.52f, cy - r * 0.38f),
                size = Size(r * 1.04f, r * 0.85f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            drawOval(
                color = Color(0xFF5AA8D6).copy(alpha = 0.75f),
                topLeft = Offset(potX - r * 0.46f, cy - r * 0.42f),
                size = Size(r * 0.92f, r * 0.25f)
            )
            // Board + garlic slicing
            val boardX = cx + r * 0.62f
            drawRoundRect(
                color = Color(0xFFCFA578),
                topLeft = Offset(boardX - r * 0.56f, cy + r * 0.1f),
                size = Size(r * 1.12f, r * 0.38f),
                cornerRadius = CornerRadius(10f, 10f)
            )
            drawCircle(color = Color(0xFFF3E5C8), radius = 14f, center = Offset(boardX - 18f, cy + 4f))
            drawCircle(color = Color(0xFFF3E5C8), radius = 12f, center = Offset(boardX + 6f, cy + 4f))
            val knifeLift = sin(angle * 2f) * 14f
            drawLine(
                color = Color(0xFFDCE2E8),
                start = Offset(boardX - 16f, cy - 28f - knifeLift),
                end = Offset(boardX + 28f, cy + 4f),
                strokeWidth = 10f,
                cap = StrokeCap.Round
            )
        }

        StepVisualType.BOIL_PASTA -> {
            drawBurnerGlow(HeatLevel.HIGH, cx, cy + r * 0.62f, r * 0.85f, p)
            drawRoundRect(
                color = Color(0xFF7B8187),
                topLeft = Offset(cx - r * 0.82f, cy - r * 0.44f),
                size = Size(r * 1.64f, r * 0.96f),
                cornerRadius = CornerRadius(18f, 18f)
            )
            drawOval(
                color = Color(0xFF66B3DB),
                topLeft = Offset(cx - r * 0.74f, cy - r * 0.5f),
                size = Size(r * 1.48f, r * 0.34f)
            )
            // Swaying pasta strands + rolling bubbles
            for (i in -2..2) {
                val sway = sin(angle + i) * 10f
                drawLine(
                    color = Color(0xFFF5D77F),
                    start = Offset(cx + i * 16f, cy - r * 0.4f),
                    end = Offset(cx + i * 20f + sway, cy - r * 0.05f),
                    strokeWidth = 6f,
                    cap = StrokeCap.Round
                )
            }
            for (i in 0..5) {
                val bp = (p + i * 0.17f) % 1f
                drawCircle(
                    color = Color.White.copy(alpha = (1f - bp) * 0.85f),
                    radius = 5f + bp * 5f,
                    center = Offset(cx + (i - 2.5f) * 24f, cy - r * 0.25f - bp * 26f)
                )
            }
            drawSteamWisps(cx, cy - r * 0.52f, r * 0.5f, p, 3)
        }

        StepVisualType.TOAST_GARLIC -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Golden oil pool
            drawOval(
                color = Color(0xFFDDA93B).copy(alpha = 0.7f),
                topLeft = Offset(cx - r * 0.75f, cy - r * 0.32f),
                size = Size(r * 1.5f, r * 0.64f)
            )
            // Pale golden garlic coins with tiny gentle micro-bubbles
            val garlicPts = listOf(
                Offset(cx - r * 0.35f, cy - r * 0.1f),
                Offset(cx + r * 0.1f, cy - r * 0.14f),
                Offset(cx - r * 0.1f, cy + r * 0.12f),
                Offset(cx + r * 0.34f, cy + r * 0.08f)
            )
            garlicPts.forEachIndexed { idx, pt ->
                val drift = sin(angle + idx) * 4f
                val center = Offset(pt.x + drift, pt.y)
                drawCircle(color = Color(0xFFF6E7BE), radius = 13f, center = center)
                drawCircle(
                    color = Color(0xFFFFF2C6).copy(alpha = 0.65f),
                    radius = 16f + (p * 4f),
                    center = center,
                    style = Stroke(width = 2.5f)
                )
            }
        }

        StepVisualType.EMULSIFY_SAUCE -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Glossy pasta ribbons tossing
            for (i in 0..4) {
                val lift = sin(angle + i * 0.9f) * 12f
                drawArc(
                    color = Color(0xFFF1C962),
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(cx - r * 0.55f + i * 10f, cy - r * 0.28f - lift),
                    size = Size(r * 0.85f, r * 0.45f),
                    style = Stroke(width = 8f, cap = StrokeCap.Round)
                )
            }
            // Splash of cloudy pasta water pouring from top-left
            drawLine(
                color = Color(0xFFEAE5D7).copy(alpha = 0.8f),
                start = Offset(cx - r * 0.85f, cy - r * 0.82f),
                end = Offset(cx - r * 0.2f, cy - r * 0.08f),
                strokeWidth = 7f,
                cap = StrokeCap.Round
            )
        }

        StepVisualType.PREP_CHICKEN_SAUCE -> {
            // Left: Soy-honey sauce bowl; Right: Patting chicken dry
            drawCircle(color = Color(0xFFEBE3D8), radius = r * 0.45f, center = Offset(cx - r * 0.6f, cy))
            drawCircle(color = Color(0xFF703418), radius = r * 0.35f, center = Offset(cx - r * 0.6f, cy))
            drawRoundRect(
                color = Color(0xFFF3C6B6),
                topLeft = Offset(cx + r * 0.18f, cy - r * 0.15f),
                size = Size(r * 0.68f, r * 0.45f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            val towelY = cy - r * 0.36f + sin(angle * 2f) * 10f
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(cx + r * 0.24f, towelY),
                size = Size(r * 0.56f, r * 0.26f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }

        StepVisualType.SEAR_CHICKEN -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Spaced chicken cubes (no crowding!) browning golden
            val cubes = listOf(
                Offset(cx - r * 0.48f, cy - r * 0.12f),
                Offset(cx, cy - r * 0.18f),
                Offset(cx + r * 0.44f, cy - r * 0.08f),
                Offset(cx - r * 0.24f, cy + r * 0.16f),
                Offset(cx + r * 0.2f, cy + r * 0.16f)
            )
            cubes.forEachIndexed { idx, pt ->
                drawRoundRect(
                    color = Color(0xFFC87439),
                    topLeft = Offset(pt.x - 16f, pt.y - 11f),
                    size = Size(32f, 24f),
                    cornerRadius = CornerRadius(8f, 8f)
                )
                drawRoundRect(
                    color = Color(0xFFF6E3CE),
                    topLeft = Offset(pt.x - 14f, pt.y - 14f),
                    size = Size(28f, 16f),
                    cornerRadius = CornerRadius(7f, 7f)
                )
                val sparkAlpha = ((sin(angle * 3f + idx) + 1f) * 0.5f) * 0.85f
                drawCircle(
                    color = Color(0xFFFFD86B).copy(alpha = sparkAlpha),
                    radius = 3.5f,
                    center = Offset(pt.x + 18f, pt.y - 14f)
                )
            }
        }

        StepVisualType.STEAM_BROCCOLI -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Bright emerald broccoli florets steaming
            for (i in 0..3) {
                val bx = cx - r * 0.45f + i * r * 0.3f
                val by = cy + (if (i % 2 == 0) -8f else 10f)
                drawCircle(color = Color(0xFF3E8E4E), radius = 16f, center = Offset(bx, by))
                drawCircle(color = Color(0xFF56B267), radius = 10f, center = Offset(bx - 4f, by - 4f))
            }
            drawSteamWisps(cx, cy - r * 0.35f, r * 0.5f, p, 3)
        }

        StepVisualType.GLAZE_BUBBLE -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            drawOval(
                color = Color(0xFF7B381B),
                topLeft = Offset(cx - r * 0.78f, cy - r * 0.34f),
                size = Size(r * 1.56f, r * 0.68f)
            )
            // Glossy honey-soy glaze bubbles
            for (i in 0..4) {
                val bp = (p + i * 0.2f) % 1f
                drawCircle(
                    color = Color(0xFFE08C45).copy(alpha = (1f - bp) * 0.9f),
                    radius = 6f + bp * 10f,
                    center = Offset(cx + (i - 2) * r * 0.28f, cy + (if (i % 2 == 0) -10f else 10f)),
                    style = Stroke(width = 3.5f)
                )
            }
        }

        StepVisualType.WARM_RICE -> {
            drawCircle(color = Color(0xFFEBE3D8), radius = r * 0.86f, center = Offset(cx, cy + 8f))
            drawCircle(color = Color(0xFFFAF6F0), radius = r * 0.72f, center = Offset(cx, cy + 8f))
            drawSteamWisps(cx, cy - r * 0.3f, r * 0.4f, p, 3)
        }

        StepVisualType.OIL_SHIMMER_TEST -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            val tiltDeg = sin(angle) * 7f
            rotate(degrees = tiltDeg, pivot = Offset(cx, cy)) {
                drawSkillet(cx, cy, r)
                drawOval(
                    color = Color(0xFFE4B444).copy(alpha = 0.75f),
                    topLeft = Offset(cx - r * 0.7f + sin(angle) * 18f, cy - r * 0.26f),
                    size = Size(r * 1.32f, r * 0.52f)
                )
            }
        }

        StepVisualType.LACY_FRIED_EGG -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Crispy golden lacy rim
            val puff = 0.94f + 0.06f * sin(angle * 2f)
            drawCircle(color = Color(0xFFD68D36), radius = r * 0.48f * puff, center = Offset(cx, cy))
            drawCircle(color = Color(0xFFFFFDF9), radius = r * 0.42f * puff, center = Offset(cx, cy))
            drawCircle(color = Color(0xFFF6AA26), radius = r * 0.19f, center = Offset(cx, cy))
        }

        StepVisualType.ROAST_POTATOES -> {
            // 400F glowing oven glow + baking sheet + halved baby potatoes
            drawRoundRect(
                color = Color(0xFF47352E),
                topLeft = Offset(cx - r * 1.15f, cy - r * 0.65f),
                size = Size(r * 2.3f, r * 1.3f),
                cornerRadius = CornerRadius(18f, 18f)
            )
            drawRoundRect(
                color = Color(0xFFD8D0C5),
                topLeft = Offset(cx - r * 0.95f, cy - r * 0.48f),
                size = Size(r * 1.9f, r * 0.96f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            for (i in 0..5) {
                val px = cx - r * 0.62f + (i % 3) * r * 0.62f
                val py = cy + (if (i < 3) -r * 0.18f else r * 0.18f)
                drawCircle(color = Color(0xFFC98B41), radius = 17f, center = Offset(px, py))
                drawCircle(color = Color(0xFFF0D59B), radius = 11f, center = Offset(px, py))
            }
            drawSteamWisps(cx, cy - r * 0.45f, r * 0.65f, p, 3)
        }

        StepVisualType.PREP_SALMON -> {
            drawRoundRect(
                color = Color(0xFFDCD5CA),
                topLeft = Offset(cx - r * 0.95f, cy - r * 0.48f),
                size = Size(r * 1.9f, r * 0.96f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            drawRoundRect(
                color = Color(0xFFE97B5E),
                topLeft = Offset(cx - r * 0.55f, cy - r * 0.28f),
                size = Size(r * 1.1f, r * 0.56f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            // Lemon wheel + oil brush gliding across
            drawCircle(color = Color(0xFFF7D54A), radius = 16f, center = Offset(cx, cy))
            val bx = cx + sin(angle) * r * 0.45f
            drawLine(
                color = Color(0xFF9C7B56),
                start = Offset(bx + 20f, cy - r * 0.6f),
                end = Offset(bx, cy - 8f),
                strokeWidth = 7f,
                cap = StrokeCap.Round
            )
        }

        StepVisualType.ROAST_TOGETHER -> {
            drawRoundRect(
                color = Color(0xFFD8D0C5),
                topLeft = Offset(cx - r * 1.0f, cy - r * 0.52f),
                size = Size(r * 2.0f, r * 1.04f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            // Potatoes on edges, salmon in center
            listOf(-0.68f, 0.68f).forEach { sx ->
                drawCircle(color = Color(0xFFD29346), radius = 14f, center = Offset(cx + sx * r, cy - 18f))
                drawCircle(color = Color(0xFFD29346), radius = 14f, center = Offset(cx + sx * r, cy + 18f))
            }
            drawRoundRect(
                color = Color(0xFFF08B70),
                topLeft = Offset(cx - r * 0.4f, cy - r * 0.26f),
                size = Size(r * 0.8f, r * 0.52f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            drawSteamWisps(cx, cy - r * 0.4f, r * 0.55f, p, 3)
        }

        StepVisualType.SIMMER_SOUP -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r * 0.85f, p)
            drawCircle(color = Color(0xFF7B8187), radius = r * 0.78f, center = Offset(cx, cy))
            drawCircle(color = Color(0xFFD64428), radius = r * 0.66f, center = Offset(cx, cy))
            // Lazy soup blips
            for (i in 0..3) {
                val bp = (p + i * 0.25f) % 1f
                drawCircle(
                    color = Color(0xFFFFA585).copy(alpha = (1f - bp) * 0.8f),
                    radius = 4f + bp * 9f,
                    center = Offset(cx + (i - 1.5f) * 26f, cy + (if (i % 2 == 0) -14f else 14f)),
                    style = Stroke(width = 3f)
                )
            }
        }

        StepVisualType.TOAST_GRILLED_CHEESE -> {
            drawBurnerGlow(heatLevel, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Golden toast + melty cheddar
            drawRoundRect(
                color = Color(0xFFD69043),
                topLeft = Offset(cx - r * 0.46f, cy - r * 0.26f),
                size = Size(r * 0.92f, r * 0.52f),
                cornerRadius = CornerRadius(12f, 12f)
            )
            drawRoundRect(
                color = Color(0xFFF9BE38),
                topLeft = Offset(cx - r * 0.42f, cy + r * 0.16f),
                size = Size(r * 0.84f, 8f),
                cornerRadius = CornerRadius(4f, 4f)
            )
        }

        StepVisualType.GARNISH_SERVE -> {
            drawCircle(color = Color(0xFFF5EFE6), radius = r * 0.84f, center = Offset(cx, cy + 6f))
            drawCircle(color = Color(0xFFD64428), radius = r * 0.68f, center = Offset(cx, cy + 6f))
            for (i in 0..2) {
                val drop = ((p + i * 0.3f) % 1f)
                drawOval(
                    color = Color(0xFF4F9653),
                    topLeft = Offset(cx - 24f + i * 20f, cy - r * 0.55f + drop * r * 0.58f),
                    size = Size(18f, 11f)
                )
            }
        }
    }
}

private fun DrawScope.drawSkillScene(
    diagramType: SkillDiagramType,
    p: Float,
    interactiveHeatIdx: Int,
    interactiveFlavorIdx: Int
) {
    val cx = size.width * 0.5f
    val cy = size.height * 0.54f
    val r = minOf(size.width, size.height) * 0.36f
    val angle = p * 2f * PI.toFloat()

    when (diagramType) {
        SkillDiagramType.CLAW_GRIP -> {
            // Wooden cutting board
            drawRoundRect(
                color = Color(0xFFCDA377),
                topLeft = Offset(cx - r * 1.25f, cy + r * 0.18f),
                size = Size(r * 2.5f, r * 0.45f),
                cornerRadius = CornerRadius(14f, 14f)
            )
            // Carrot cylinder
            drawRoundRect(
                color = Color(0xFFE5742E),
                topLeft = Offset(cx - r * 0.72f, cy - r * 0.12f),
                size = Size(r * 1.05f, r * 0.32f),
                cornerRadius = CornerRadius(24f, 24f)
            )
            // Cut carrot coins sliding right
            for (i in 0..2) {
                drawCircle(
                    color = Color(0xFFFF8F47),
                    radius = 12f,
                    center = Offset(cx + r * (0.5f + i * 0.18f), cy + r * 0.08f)
                )
            }
            // Curled "claw" knuckles guarding fingertips
            drawArc(
                color = Color(0xFFF3C3A3),
                startAngle = 195f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(cx - r * 0.44f, cy - r * 0.44f),
                size = Size(r * 0.44f, r * 0.52f),
                style = Stroke(width = 14f, cap = StrokeCap.Round)
            )
            // Rocking chef knife blade gliding safely along knuckle
            val rockOffset = (1f - cos(angle * 2f)) * 0.5f
            val tipY = cy + r * 0.16f - rockOffset * 10f
            val heelY = cy + r * 0.16f - (1f - rockOffset) * r * 0.48f
            drawLine(
                color = Color(0xFFE6ECEF),
                start = Offset(cx + r * 0.06f, heelY),
                end = Offset(cx + r * 0.34f, tipY),
                strokeWidth = 14f,
                cap = StrokeCap.Round
            )
        }

        SkillDiagramType.HEAT_SPECTRUM -> {
            val heat = when (interactiveHeatIdx) {
                0 -> HeatLevel.LOW
                1 -> HeatLevel.MEDIUM_LOW
                2 -> HeatLevel.MEDIUM_HIGH
                else -> HeatLevel.HIGH
            }
            drawBurnerGlow(heat, cx, cy + r * 0.58f, r, p)
            drawSkillet(cx, cy, r)
            // Show bubbles/shimmer corresponding to selected heat level
            val bubbleSpeed = 1f + interactiveHeatIdx * 1.4f
            val bubbleCount = 2 + interactiveHeatIdx * 3
            for (i in 0 until bubbleCount) {
                val bp = ((p * bubbleSpeed) + i.toFloat() / bubbleCount) % 1f
                val bx = cx - r * 0.5f + (i.toFloat() / bubbleCount) * r
                drawCircle(
                    color = Color(0xFFFFD878).copy(alpha = (1f - bp) * 0.85f),
                    radius = 4f + bp * (4f + interactiveHeatIdx * 3f),
                    center = Offset(bx, cy - bp * 12f),
                    style = Stroke(width = 3f)
                )
            }
        }

        SkillDiagramType.OIL_SHIMMER -> {
            // Left: Cold oil slow blob; Right: Warm shimmering oil + dancing water bead
            val leftX = cx - r * 0.65f
            val rightX = cx + r * 0.65f
            drawCircle(color = Color(0xFF473E3A), radius = r * 0.55f, center = Offset(leftX, cy))
            drawCircle(color = Color(0xFFDDA83D).copy(alpha = 0.7f), radius = r * 0.25f, center = Offset(leftX, cy))

            drawBurnerGlow(HeatLevel.MEDIUM_HIGH, rightX, cy + r * 0.55f, r * 0.5f, p)
            drawCircle(color = Color(0xFF473E3A), radius = r * 0.55f, center = Offset(rightX, cy))
            drawCircle(color = Color(0xFFEFC14E).copy(alpha = 0.85f), radius = r * 0.44f, center = Offset(rightX, cy))
            // Dancing mercury water drop
            val bx = rightX + cos(angle * 3f) * r * 0.2f
            val by = cy + sin(angle * 4f) * r * 0.16f
            drawCircle(color = Color(0xFF8ED6FF), radius = 8f, center = Offset(bx, by))
        }

        SkillDiagramType.FLAVOR_BALANCE -> {
            drawCircle(color = Color(0xFFEFE8DC), radius = r * 0.74f, center = Offset(cx, cy + 6f))
            drawCircle(color = Color(0xFFD65E3B), radius = r * 0.58f, center = Offset(cx, cy + 6f))
            val dropColor = when (interactiveFlavorIdx) {
                0 -> Color.White // Salt crystal
                1 -> Color(0xFFF7D547) // Lemon drop
                else -> Color(0xFFFFE58A) // Butter knob
            }
            for (i in 0..2) {
                val drop = (p + i * 0.3f) % 1f
                drawCircle(
                    color = dropColor,
                    radius = 7f,
                    center = Offset(cx + (i - 1) * 18f, cy - r * 0.55f + drop * r * 0.55f)
                )
            }
        }

        SkillDiagramType.DONENESS_SAFE -> {
            // Salmon fillet + thermometer needle rising to safe green zone
            drawRoundRect(
                color = Color(0xFFF18E72),
                topLeft = Offset(cx - r * 0.65f, cy - r * 0.2f),
                size = Size(r * 1.3f, r * 0.58f),
                cornerRadius = CornerRadius(18f, 18f)
            )
            val fillFrac = 0.35f + 0.55f * ((sin(angle - PI / 2).toFloat() + 1f) * 0.5f)
            drawRoundRect(
                color = Color(0xFF3A322E),
                topLeft = Offset(cx - r * 0.9f, cy - r * 0.64f),
                size = Size(r * 1.8f, 18f),
                cornerRadius = CornerRadius(9f, 9f)
            )
            drawRoundRect(
                color = if (fillFrac > 0.7f) Color(0xFF56B870) else Color(0xFFE9A13B),
                topLeft = Offset(cx - r * 0.9f, cy - r * 0.64f),
                size = Size(r * 1.8f * fillFrac, 18f),
                cornerRadius = CornerRadius(9f, 9f)
            )
        }

        SkillDiagramType.PANTRY_SWAPS -> {
            val pulse = 0.92f + 0.08f * sin(angle)
            drawRoundRect(
                color = Color(0xFFC85A32),
                topLeft = Offset(cx - r * 1.05f, cy - r * 0.38f * pulse),
                size = Size(r * 0.72f, r * 0.76f * pulse),
                cornerRadius = CornerRadius(16f, 16f)
            )
            drawRoundRect(
                color = Color(0xFF3E6B4C),
                topLeft = Offset(cx + r * 0.33f, cy - r * 0.38f * pulse),
                size = Size(r * 0.72f, r * 0.76f * pulse),
                cornerRadius = CornerRadius(16f, 16f)
            )
            val arrowX = cx - r * 0.18f + p * r * 0.36f
            drawCircle(color = Color(0xFFF3B75E), radius = 9f, center = Offset(arrowX, cy))
        }
    }
}
