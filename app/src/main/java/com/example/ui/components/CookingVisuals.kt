package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.LocalizedCookingContent
import com.example.model.ActiveTimer
import com.example.model.AppLanguage
import com.example.model.HeatLevel
import com.example.model.Recipe
import com.example.model.RecipeVisualStyle
import com.example.model.SkillDiagramType
import com.example.model.formatDuration
import com.example.ui.theme.JetBrainsMonoFontFamily

@Composable
fun RecipeArtwork(
    recipe: Recipe,
    modifier: Modifier = Modifier
) {
    if (recipe.imageResId != null) {
        Image(
            painter = painterResource(id = recipe.imageResId),
            contentDescription = recipe.title,
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    } else {
        val bgColors = when (recipe.visualStyle) {
            RecipeVisualStyle.SALMON -> listOf(Color(0xFF28473A), Color(0xFF426B56))
            RecipeVisualStyle.SOUP -> listOf(Color(0xFF9E3323), Color(0xFFD15B3B))
            RecipeVisualStyle.CRISPY_RICE -> listOf(Color(0xFF563B28), Color(0xFF8C6240))
            else -> listOf(Color(0xFFC85A32), Color(0xFFE08B5A))
        }
        Box(
            modifier = modifier.background(Brush.linearGradient(bgColors)),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width * 0.5f
                val cy = size.height * 0.52f
                val r = minOf(size.width, size.height) * 0.34f

                when (recipe.visualStyle) {
                    RecipeVisualStyle.SALMON -> {
                        // Baking sheet & salmon fillets with lemon slices
                        drawRoundRect(
                            color = Color(0xFFDCD6CC),
                            topLeft = Offset(cx - r * 1.45f, cy - r * 0.9f),
                            size = Size(r * 2.9f, r * 1.8f),
                            cornerRadius = CornerRadius(24f, 24f)
                        )
                        drawRoundRect(
                            color = Color(0xFFF6EFE6),
                            topLeft = Offset(cx - r * 1.32f, cy - r * 0.78f),
                            size = Size(r * 2.64f, r * 1.56f),
                            cornerRadius = CornerRadius(16f, 16f)
                        )
                        // Baby potatoes
                        val potatoOffsets = listOf(
                            Offset(cx - r * 0.85f, cy - r * 0.4f),
                            Offset(cx - r * 0.95f, cy + r * 0.25f),
                            Offset(cx + r * 0.9f, cy - r * 0.35f),
                            Offset(cx + r * 0.82f, cy + r * 0.32f)
                        )
                        potatoOffsets.forEach { pt ->
                            drawCircle(Color(0xFFD6A456), radius = r * 0.2f, center = pt)
                            drawCircle(Color(0xFFE8C987), radius = r * 0.13f, center = pt)
                        }
                        // Salmon fillet
                        drawRoundRect(
                            color = Color(0xFFE87A5D),
                            topLeft = Offset(cx - r * 0.48f, cy - r * 0.42f),
                            size = Size(r * 0.96f, r * 0.84f),
                            cornerRadius = CornerRadius(20f, 20f)
                        )
                        // Lemon wheel
                        drawCircle(Color(0xFFF7D147), radius = r * 0.22f, center = Offset(cx, cy))
                        drawCircle(Color(0xFFFFEA8A), radius = r * 0.17f, center = Offset(cx, cy))
                    }

                    RecipeVisualStyle.SOUP -> {
                        // Ceramic bowl of tomato soup + basil leaf + grilled cheese
                        drawCircle(
                            color = Color(0xFFF5EFE6),
                            radius = r * 1.05f,
                            center = Offset(cx - r * 0.22f, cy)
                        )
                        drawCircle(
                            color = Color(0xFFD64527),
                            radius = r * 0.85f,
                            center = Offset(cx - r * 0.22f, cy)
                        )
                        drawCircle(
                            color = Color(0xFFFFE5B4).copy(alpha = 0.35f),
                            radius = r * 0.62f,
                            center = Offset(cx - r * 0.22f, cy),
                            style = Stroke(width = 6f)
                        )
                        // Basil leaves
                        drawOval(
                            color = Color(0xFF4B8B4B),
                            topLeft = Offset(cx - r * 0.38f, cy - r * 0.22f),
                            size = Size(r * 0.34f, r * 0.2f)
                        )
                        // Golden grilled cheese triangle
                        val breadPath = Path().apply {
                            moveTo(cx + r * 0.45f, cy + r * 0.65f)
                            lineTo(cx + r * 1.35f, cy + r * 0.65f)
                            lineTo(cx + r * 1.05f, cy - r * 0.35f)
                            close()
                        }
                        drawPath(breadPath, color = Color(0xFFE09F43))
                    }

                    RecipeVisualStyle.CRISPY_RICE -> {
                        // Stoneware bowl with rice grains and sunny-side fried egg
                        drawCircle(Color(0xFF2B2523), radius = r * 1.12f, center = Offset(cx, cy))
                        drawCircle(Color(0xFFF7F2EA), radius = r * 0.96f, center = Offset(cx, cy))
                        // Egg white with crispy golden edge
                        drawCircle(Color(0xFFD9933B), radius = r * 0.62f, center = Offset(cx, cy))
                        drawCircle(Color(0xFFFFFDF9), radius = r * 0.56f, center = Offset(cx, cy))
                        // Yolk
                        drawCircle(Color(0xFFF5A623), radius = r * 0.24f, center = Offset(cx, cy))
                        drawCircle(
                            Color(0xFFFFD670),
                            radius = r * 0.08f,
                            center = Offset(cx - r * 0.07f, cy - r * 0.07f)
                        )
                    }

                    else -> Unit
                }
            }
        }
    }
}

@Composable
fun HeatGaugeBadge(
    heatLevel: HeatLevel,
    modifier: Modifier = Modifier,
    language: AppLanguage = AppLanguage.ENGLISH
) {
    val activeColor = when (heatLevel) {
        HeatLevel.NONE -> MaterialTheme.colorScheme.secondary
        HeatLevel.LOW, HeatLevel.MEDIUM_LOW -> MaterialTheme.colorScheme.tertiary
        HeatLevel.MEDIUM -> MaterialTheme.colorScheme.primary
        HeatLevel.MEDIUM_HIGH, HeatLevel.HIGH, HeatLevel.OVEN_400 -> MaterialTheme.colorScheme.error
    }
    val localizedHeat = LocalizedCookingContent.heatLabel(heatLevel, language)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = activeColor.copy(alpha = 0.12f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Whatshot,
                contentDescription = localizedHeat,
                tint = activeColor,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = if (language == AppLanguage.ENGLISH) {
                    "$localizedHeat · ${heatLevel.burnerHint}"
                } else {
                    localizedHeat
                },
                style = MaterialTheme.typography.labelMedium,
                color = activeColor,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun SkillDiagramCanvas(
    diagramType: SkillDiagramType,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val surfaceLow = MaterialTheme.colorScheme.surfaceContainerLow
    val ink = MaterialTheme.colorScheme.onSurface

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(148.dp),
        shape = RoundedCornerShape(20.dp),
        color = surfaceLow
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            val w = size.width
            val h = size.height
            when (diagramType) {
                SkillDiagramType.CLAW_GRIP -> {
                    // Cutting board + vegetable + knife blade + curled knuckle arc
                    drawRoundRect(
                        color = Color(0xFFD6B48C),
                        topLeft = Offset(w * 0.08f, h * 0.65f),
                        size = Size(w * 0.84f, h * 0.28f),
                        cornerRadius = CornerRadius(14f, 14f)
                    )
                    // Carrot/onion slice
                    drawRoundRect(
                        color = secondary,
                        topLeft = Offset(w * 0.25f, h * 0.42f),
                        size = Size(w * 0.45f, h * 0.24f),
                        cornerRadius = CornerRadius(24f, 24f)
                    )
                    // Curled "claw" knuckles guarding fingers
                    drawArc(
                        color = primary,
                        startAngle = 190f,
                        sweepAngle = 155f,
                        useCenter = false,
                        topLeft = Offset(w * 0.26f, h * 0.14f),
                        size = Size(w * 0.22f, h * 0.35f),
                        style = Stroke(width = 12f, cap = StrokeCap.Round)
                    )
                    // Knife blade resting safely next to knuckles
                    drawLine(
                        color = ink.copy(alpha = 0.75f),
                        start = Offset(w * 0.51f, h * 0.1f),
                        end = Offset(w * 0.51f, h * 0.66f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }

                SkillDiagramType.HEAT_SPECTRUM -> {
                    val colors = listOf(
                        Color(0xFF4C9F70),
                        Color(0xFFD9B23B),
                        Color(0xFFE07A33),
                        Color(0xFFC83E2B)
                    )
                    val barW = (w * 0.82f) / 4f
                    colors.forEachIndexed { idx, c ->
                        val left = w * 0.09f + idx * (barW + 8f)
                        val barH = h * (0.35f + idx * 0.16f)
                        drawRoundRect(
                            color = c,
                            topLeft = Offset(left, h * 0.85f - barH),
                            size = Size(barW - 8f, barH),
                            cornerRadius = CornerRadius(14f, 14f)
                        )
                    }
                }

                SkillDiagramType.OIL_SHIMMER -> {
                    // Pan cross section + shimmering oil ripples
                    drawRoundRect(
                        color = ink.copy(alpha = 0.7f),
                        topLeft = Offset(w * 0.12f, h * 0.58f),
                        size = Size(w * 0.76f, h * 0.2f),
                        cornerRadius = CornerRadius(24f, 24f)
                    )
                    drawRoundRect(
                        color = tertiary.copy(alpha = 0.8f),
                        topLeft = Offset(w * 0.18f, h * 0.50f),
                        size = Size(w * 0.64f, h * 0.1f),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                    // Shimmer waves
                    for (i in 0..3) {
                        val xStart = w * (0.24f + i * 0.15f)
                        drawArc(
                            color = primary,
                            startAngle = 200f,
                            sweepAngle = 140f,
                            useCenter = false,
                            topLeft = Offset(xStart, h * 0.22f),
                            size = Size(w * 0.1f, h * 0.2f),
                            style = Stroke(width = 6f, cap = StrokeCap.Round)
                        )
                    }
                }

                SkillDiagramType.FLAVOR_BALANCE -> {
                    val center = Offset(w * 0.5f, h * 0.5f)
                    val radius = minOf(w, h) * 0.42f
                    val quadColors = listOf(primary, secondary, tertiary, Color(0xFF7B5EA7))
                    quadColors.forEachIndexed { idx, color ->
                        drawArc(
                            color = color.copy(alpha = 0.85f),
                            startAngle = idx * 90f + 4f,
                            sweepAngle = 82f,
                            useCenter = true,
                            topLeft = Offset(center.x - radius, center.y - radius),
                            size = Size(radius * 2, radius * 2)
                        )
                    }
                    drawCircle(color = surfaceLow, radius = radius * 0.36f, center = center)
                }

                SkillDiagramType.DONENESS_SAFE -> {
                    // Thermometer gauge
                    drawRoundRect(
                        color = ink.copy(alpha = 0.15f),
                        topLeft = Offset(w * 0.12f, h * 0.4f),
                        size = Size(w * 0.76f, h * 0.22f),
                        cornerRadius = CornerRadius(24f, 24f)
                    )
                    drawRoundRect(
                        color = secondary,
                        topLeft = Offset(w * 0.12f, h * 0.4f),
                        size = Size(w * 0.58f, h * 0.22f),
                        cornerRadius = CornerRadius(24f, 24f)
                    )
                    drawCircle(color = primary, radius = h * 0.18f, center = Offset(w * 0.70f, h * 0.51f))
                }

                SkillDiagramType.PANTRY_SWAPS -> {
                    // Connected swap cards
                    drawRoundRect(
                        color = primary.copy(alpha = 0.25f),
                        topLeft = Offset(w * 0.1f, h * 0.2f),
                        size = Size(w * 0.3f, h * 0.6f),
                        cornerRadius = CornerRadius(18f, 18f)
                    )
                    drawRoundRect(
                        color = secondary.copy(alpha = 0.25f),
                        topLeft = Offset(w * 0.6f, h * 0.2f),
                        size = Size(w * 0.3f, h * 0.6f),
                        cornerRadius = CornerRadius(18f, 18f)
                    )
                    drawLine(
                        color = primary,
                        start = Offset(w * 0.43f, h * 0.5f),
                        end = Offset(w * 0.57f, h * 0.5f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
            }
        }
    }
}

@Composable
fun FloatingActiveTimersBar(
    timers: List<ActiveTimer>,
    onToggle: (ActiveTimer) -> Unit,
    onDismiss: (ActiveTimer) -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(visible = timers.isNotEmpty(), modifier = modifier) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            timers.take(2).forEach { timer ->
                val containerColor = if (timer.isFinished) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surfaceContainerHigh
                }
                val contentColor = if (timer.isFinished) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onSurface
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = containerColor,
                    tonalElevation = 4.dp,
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(16.dp)
                        )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 14.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Timer,
                            contentDescription = "Active timer",
                            tint = if (timer.isFinished) contentColor else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (timer.isFinished) "${timer.label} — Done!" else timer.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = contentColor
                            )
                            Text(
                                text = formatDuration(timer.remainingSeconds),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = JetBrainsMonoFontFamily
                                ),
                                color = contentColor
                            )
                        }
                        if (!timer.isFinished) {
                            IconButton(onClick = { onToggle(timer) }) {
                                Icon(
                                    imageVector = if (timer.isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = if (timer.isRunning) "Pause timer" else "Resume timer",
                                    tint = contentColor
                                )
                            }
                        }
                        IconButton(onClick = { onDismiss(timer) }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Dismiss timer",
                                tint = contentColor
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LanguageSelectorButton(
    currentLanguage: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .testTag("language_selector_button")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Language,
                contentDescription = LocalizedCookingContent.uiStrings(currentLanguage).languageLabel,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = currentLanguage.nativeName,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguagePickerSheet(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onDismiss: () -> Unit
) {
    val strings = LocalizedCookingContent.uiStrings(selectedLanguage)
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.RecordVoiceOver,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Column {
                    Text(
                        text = strings.languageLabel,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "Recipes, voice guide & voice mic commands adapt to your language",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            AppLanguage.entries.forEach { lang ->
                val isSelected = lang == selectedLanguage
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerLow
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable {
                            onSelectLanguage(lang)
                            onDismiss()
                        }
                        .testTag("language_option_${lang.code}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = lang.nativeName,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                            )
                            Text(
                                text = "${lang.englishName} · Voice & Commands",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

