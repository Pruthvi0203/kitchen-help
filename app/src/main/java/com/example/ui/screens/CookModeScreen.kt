package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.LocalizedCookingContent
import com.example.model.ActiveTimer
import com.example.model.Recipe
import com.example.model.formatDuration
import com.example.model.formatQuantity
import com.example.ui.components.HeatGaugeBadge
import com.example.ui.components.MotionStepPlayer
import com.example.ui.state.CookSessionUiState
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.voice.VoiceCommand
import com.example.voice.VoiceUiState
import kotlinx.coroutines.flow.SharedFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CookModeScreen(
    recipe: Recipe,
    session: CookSessionUiState,
    activeTimers: Map<String, ActiveTimer>,
    voiceState: VoiceUiState,
    voiceUiEvents: SharedFlow<VoiceCommand>,
    onBack: () -> Unit,
    onStepChange: (Int) -> Unit,
    onStartOrToggleTimer: (String, String, Int) -> Unit,
    onResetTimer: (String, String, Int) -> Unit,
    onFinishDish: () -> Unit,
    onDismissCelebration: () -> Unit,
    onReadStepAloud: (Int) -> Unit,
    onStopVoice: () -> Unit,
    onToggleAutoRead: () -> Unit,
    onToggleListening: () -> Unit,
    onMicPermissionDenied: () -> Unit,
    onOpenLanguagePicker: () -> Unit
) {
    BackHandler(onBack = {
        onStopVoice()
        onBack()
    })

    val context = LocalContext.current
    val view = LocalView.current
    DisposableEffect(view) {
        view.keepScreenOn = true
        onDispose {
            view.keepScreenOn = false
            onStopVoice()
        }
    }

    var showIngredientsSheet by remember { mutableStateOf(false) }
    var showRescueTips by remember { mutableStateOf(false) }

    val lang = voiceState.language
    val strings = LocalizedCookingContent.uiStrings(lang)
    val localizedRecipeTitle = LocalizedCookingContent.localizedTitle(recipe, lang)
    val safeStepIdx = session.currentStepIndex.coerceIn(0, (recipe.steps.size - 1).coerceAtLeast(0))
    val step = recipe.steps[safeStepIdx]
    val locStep = LocalizedCookingContent.localizedStep(recipe.id, step, lang)
    val totalSteps = recipe.steps.size
    val isLastStep = safeStepIdx == totalSteps - 1
    val stepTimerId = "step_${recipe.id}_${step.stepNumber}"
    val activeStepTimer = activeTimers[stepTimerId]

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onToggleListening()
        } else {
            onMicPermissionDenied()
        }
    }

    LaunchedEffect(recipe.id, safeStepIdx, voiceState.autoReadEnabled, lang) {
        if (voiceState.autoReadEnabled) {
            onReadStepAloud(safeStepIdx)
        }
    }

    LaunchedEffect(voiceUiEvents) {
        voiceUiEvents.collect { cmd ->
            when (cmd) {
                VoiceCommand.READ_RESCUE -> showRescueTips = true
                VoiceCommand.SHOW_INGREDIENTS -> showIngredientsSheet = true
                else -> Unit
            }
        }
    }

    Scaffold(
        topBar = {
            Surface(color = MaterialTheme.colorScheme.surface) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = {
                                onStopVoice()
                                onBack()
                            },
                            modifier = Modifier.testTag("cook_mode_close")
                        ) {
                            Icon(Icons.Filled.Close, contentDescription = "Exit cook mode")
                        }
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "STEP ${safeStepIdx + 1} OF $totalSteps · ${lang.nativeName}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = localizedRecipeTitle,
                                style = MaterialTheme.typography.titleSmall,
                                maxLines = 1
                            )
                        }
                        IconButton(
                            onClick = onOpenLanguagePicker,
                            modifier = Modifier.testTag("cook_mode_language_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Language,
                                contentDescription = strings.languageLabel,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = onToggleAutoRead,
                            modifier = Modifier.testTag("cook_mode_auto_voice_toggle")
                        ) {
                            Icon(
                                imageVector = if (voiceState.autoReadEnabled) {
                                    Icons.AutoMirrored.Filled.VolumeUp
                                } else {
                                    Icons.AutoMirrored.Filled.VolumeOff
                                },
                                contentDescription = if (voiceState.autoReadEnabled) {
                                    "Mute automatic step voice"
                                } else {
                                    "Enable automatic step voice"
                                },
                                tint = if (voiceState.autoReadEnabled) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                        IconButton(
                            onClick = { showIngredientsSheet = true },
                            modifier = Modifier.testTag("cook_mode_ingredients_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Kitchen,
                                contentDescription = "Ingredients"
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { (safeStepIdx + 1).toFloat() / totalSteps.coerceAtLeast(1) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                    )
                }
            }
        },
        bottomBar = {
            Surface(
                tonalElevation = 6.dp,
                shadowElevation = 8.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            showRescueTips = false
                            onStepChange(safeStepIdx - 1)
                        },
                        enabled = safeStepIdx > 0,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("cook_prev_step_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.backButton)
                    }

                    Button(
                        onClick = {
                            showRescueTips = false
                            if (isLastStep) {
                                onFinishDish()
                            } else {
                                onStepChange(safeStepIdx + 1)
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isLastStep) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .weight(1.4f)
                            .height(54.dp)
                            .testTag("cook_next_step_button")
                    ) {
                        Text(
                            text = if (isLastStep) strings.finishButton else strings.nextStepButton,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = if (isLastStep) Icons.Filled.Check else Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    MotionStepPlayer(
                        visualType = step.visualType,
                        heatLevel = step.heatLevel,
                        caption = locStep.sensoryCue
                    )
                }

                // Voice Coach & Hands-Free Control Bar
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                FilledTonalButton(
                                    onClick = {
                                        if (voiceState.isSpeaking) {
                                            onStopVoice()
                                        } else {
                                            onReadStepAloud(safeStepIdx)
                                        }
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("cook_voice_read_button")
                                ) {
                                    Icon(
                                        imageVector = if (voiceState.isSpeaking) {
                                            Icons.Filled.Stop
                                        } else {
                                            Icons.AutoMirrored.Filled.VolumeUp
                                        },
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (voiceState.isSpeaking) strings.stopVoice else strings.readStepAloud
                                    )
                                }

                                OutlinedButton(
                                    onClick = {
                                        val hasMic = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.RECORD_AUDIO
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (hasMic) {
                                            onToggleListening()
                                        } else {
                                            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("cook_voice_mic_button")
                                ) {
                                    Icon(
                                        imageVector = if (voiceState.isListening) {
                                            Icons.Filled.GraphicEq
                                        } else {
                                            Icons.Filled.Mic
                                        },
                                        contentDescription = null,
                                        tint = if (voiceState.isListening) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        },
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (voiceState.isListening) strings.listeningLabel else strings.voiceCommandLabel
                                    )
                                }
                            }

                            val helperLine = voiceState.statusNote ?: when {
                                voiceState.isSpeaking -> "${strings.readStepAloud} (${lang.nativeName})..."
                                voiceState.autoReadEnabled -> strings.voiceHintAutoOn
                                else -> strings.voiceHintMuted
                            }
                            Text(
                                text = helperLine,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                item {
                    HeatGaugeBadge(
                        heatLevel = step.heatLevel,
                        language = lang
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = locStep.title,
                            style = MaterialTheme.typography.displayMedium
                        )
                        Text(
                            text = locStep.instruction,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                lineHeight = MaterialTheme.typography.headlineSmall.lineHeight
                            )
                        )
                    }
                }

                // Built-in Live Step Timer
                if (step.timerSeconds != null) {
                    item {
                        val remaining = activeStepTimer?.remainingSeconds ?: step.timerSeconds
                        val isRunning = activeStepTimer?.isRunning == true
                        val isFinished = activeStepTimer?.isFinished == true
                        val progressFraction = 1f - (remaining.toFloat() / step.timerSeconds.coerceAtLeast(1))

                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = if (isFinished) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = if (isFinished) "${step.timerLabel} — Ready!" else step.timerLabel,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        Text(
                                            text = formatDuration(remaining),
                                            style = MaterialTheme.typography.displayLarge.copy(
                                                fontFamily = JetBrainsMonoFontFamily
                                            ),
                                            color = if (isFinished) {
                                                MaterialTheme.colorScheme.secondary
                                            } else {
                                                MaterialTheme.colorScheme.primary
                                            }
                                        )
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.surface
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    onResetTimer(stepTimerId, step.timerLabel, step.timerSeconds)
                                                },
                                                modifier = Modifier.testTag("step_timer_reset")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Refresh,
                                                    contentDescription = "Reset timer"
                                                )
                                            }
                                        }
                                        Button(
                                            onClick = {
                                                onStartOrToggleTimer(stepTimerId, step.timerLabel, step.timerSeconds)
                                            },
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("step_timer_toggle")
                                        ) {
                                            Icon(
                                                imageVector = if (isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                                contentDescription = null
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                when {
                                                    isFinished -> "Restart"
                                                    isRunning -> "Pause"
                                                    else -> "Start"
                                                }
                                            )
                                        }
                                    }
                                }
                                LinearProgressIndicator(
                                    progress = { progressFraction.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(50))
                                )
                            }
                        }
                    }
                }

                // Sensory Cue Card
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Visibility,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = strings.lookListenHeader,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    text = locStep.sensoryCue,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }

                // Why This Matters Card
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = strings.whyMattersHeader,
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = step.whyItMatters,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Rescue / Troubleshooting Button & Expandable Fix
                if (step.rescueTips.isNotEmpty()) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { showRescueTips = !showRescueTips },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("step_rescue_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.SupportAgent,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (showRescueTips) "Hide Rescue Help" else strings.rescuePrompt
                                )
                            }
                            AnimatedVisibility(visible = showRescueTips) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    step.rescueTips.forEach { rescue ->
                                        Surface(
                                            shape = RoundedCornerShape(16.dp),
                                            color = MaterialTheme.colorScheme.tertiaryContainer,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(14.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = rescue.problem,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                                )
                                                Text(
                                                    text = rescue.fix,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showIngredientsSheet) {
        val scale = session.servings.toDouble() / recipe.baseServings.coerceAtLeast(1)
        ModalBottomSheet(onDismissRequest = { showIngredientsSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .navigationBarsPadding(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Ingredients (${session.servings} serving${if (session.servings > 1) "s" else ""})",
                    style = MaterialTheme.typography.titleLarge
                )
                recipe.ingredients.forEach { item ->
                    val qty = formatQuantity(item.baseAmount * scale)
                    val unit = if (item.unit.isNotEmpty()) " ${item.unit}" else ""
                    val amt = if (item.baseAmount <= 0.0) "to taste" else "$qty$unit"
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = item.name, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            text = amt,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (session.showCelebration) {
        ModalBottomSheet(onDismissRequest = onDismissCelebration) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
                    .navigationBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Celebration,
                            contentDescription = "Dish completed",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
                Text(
                    text = "Dinner is served!",
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "You just cooked ${recipe.title}. Remember to taste, add a pinch of salt or pepper if needed, and enjoy!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Button(
                    onClick = {
                        onDismissCelebration()
                        onBack()
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("finish_celebration_done")
                ) {
                    Text("Back to Kitchen")
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
