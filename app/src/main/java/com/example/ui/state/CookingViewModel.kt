package com.example.ui.state

import android.app.Application
import android.media.AudioManager
import android.media.ToneGenerator
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CookingCatalog
import com.example.data.LocalizedCookingContent
import com.example.data.ProgressPreferencesRepository
import com.example.data.UserKitchenProgress
import com.example.model.ActiveTimer
import com.example.model.AppLanguage
import com.example.model.MealType
import com.example.model.Recipe
import com.example.model.SkillLevel
import com.example.voice.CookingVoiceCoach
import com.example.voice.VoiceCommand
import com.example.voice.VoiceUiState
import com.example.voice.buildStepSpeechText
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

data class CookSessionUiState(
    val recipeId: String? = null,
    val currentStepIndex: Int = 0,
    val servings: Int = 1,
    val checkedIngredients: Set<String> = emptySet(),
    val checkedEquipment: Set<String> = emptySet(),
    val showCelebration: Boolean = false
)

class CookingViewModel(application: Application) : AndroidViewModel(application) {

    private val progressRepo = ProgressPreferencesRepository(application.applicationContext)

    val progress: StateFlow<UserKitchenProgress> = progressRepo.progressFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserKitchenProgress()
        )

    private val _selectedLevelFilter = MutableStateFlow<SkillLevel?>(null)
    val selectedLevelFilter: StateFlow<SkillLevel?> = _selectedLevelFilter.asStateFlow()

    private val _selectedMealTypeFilter = MutableStateFlow<MealType?>(null)
    val selectedMealTypeFilter: StateFlow<MealType?> = _selectedMealTypeFilter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _cookSession = MutableStateFlow(CookSessionUiState())
    val cookSession: StateFlow<CookSessionUiState> = _cookSession.asStateFlow()

    private val _activeTimers = MutableStateFlow<Map<String, ActiveTimer>>(emptyMap())
    val activeTimers: StateFlow<Map<String, ActiveTimer>> = _activeTimers.asStateFlow()

    private var timerTickerJob: Job? = null

    private val _voiceUiEvents = MutableSharedFlow<VoiceCommand>(extraBufferCapacity = 4)
    val voiceUiEvents: SharedFlow<VoiceCommand> = _voiceUiEvents.asSharedFlow()

    private val voiceCoach: CookingVoiceCoach = CookingVoiceCoach(
        context = application.applicationContext,
        onCommandRecognized = { cmd -> handleVoiceCommand(cmd) }
    )
    val voiceState: StateFlow<VoiceUiState> = voiceCoach.state

    init {
        viewModelScope.launch {
            progressRepo.progressFlow
                .map { it.selectedLanguage }
                .distinctUntilChanged()
                .collect { lang ->
                    voiceCoach.setLanguage(lang)
                }
        }
    }

    val dailyTip: String = run {
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        CookingCatalog.dailyTips[dayOfYear % CookingCatalog.dailyTips.size]
    }

    fun setLevelFilter(level: SkillLevel?) {
        _selectedLevelFilter.value = level
    }

    fun setMealTypeFilter(mealType: MealType?) {
        _selectedMealTypeFilter.value = mealType
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setAppLanguage(language: AppLanguage) {
        voiceCoach.setLanguage(language)
        viewModelScope.launch {
            progressRepo.setSelectedLanguage(language)
        }
    }

    fun toggleFavorite(recipeId: String) {
        viewModelScope.launch {
            progressRepo.toggleFavoriteRecipe(recipeId)
        }
    }

    fun toggleSkillMastered(skillId: String) {
        viewModelScope.launch {
            progressRepo.toggleSkillMastered(skillId)
        }
    }

    fun toggleToolOwned(toolId: String) {
        viewModelScope.launch {
            progressRepo.toggleToolOwned(toolId)
        }
    }

    fun openRecipePrep(recipe: Recipe) {
        _cookSession.update { current ->
            if (current.recipeId == recipe.id) {
                current.copy(showCelebration = false)
            } else {
                CookSessionUiState(
                    recipeId = recipe.id,
                    currentStepIndex = 0,
                    servings = recipe.baseServings,
                    checkedIngredients = emptySet(),
                    checkedEquipment = emptySet(),
                    showCelebration = false
                )
            }
        }
    }

    fun updateServings(servings: Int) {
        _cookSession.update { it.copy(servings = servings.coerceIn(1, 6)) }
    }

    fun toggleIngredientChecked(ingredientId: String) {
        _cookSession.update { session ->
            val updated = if (ingredientId in session.checkedIngredients) {
                session.checkedIngredients - ingredientId
            } else {
                session.checkedIngredients + ingredientId
            }
            session.copy(checkedIngredients = updated)
        }
    }

    fun toggleEquipmentChecked(equipment: String) {
        _cookSession.update { session ->
            val updated = if (equipment in session.checkedEquipment) {
                session.checkedEquipment - equipment
            } else {
                session.checkedEquipment + equipment
            }
            session.copy(checkedEquipment = updated)
        }
    }

    fun startGuidedCooking(recipe: Recipe) {
        _cookSession.update { current ->
            if (current.recipeId == recipe.id) {
                current.copy(currentStepIndex = 0, showCelebration = false)
            } else {
                CookSessionUiState(
                    recipeId = recipe.id,
                    currentStepIndex = 0,
                    servings = recipe.baseServings,
                    showCelebration = false
                )
            }
        }
    }

    fun goToStep(index: Int, maxSteps: Int) {
        _cookSession.update {
            it.copy(currentStepIndex = index.coerceIn(0, (maxSteps - 1).coerceAtLeast(0)))
        }
    }

    fun completeCooking(recipeId: String) {
        _cookSession.update { it.copy(showCelebration = true) }
        viewModelScope.launch {
            progressRepo.markRecipeCompleted(recipeId)
        }
    }

    fun dismissCelebration() {
        _cookSession.update { it.copy(showCelebration = false) }
    }

    fun startOrToggleTimer(timerId: String, label: String, totalSeconds: Int) {
        _activeTimers.update { map ->
            val existing = map[timerId]
            val updated = when {
                existing == null || existing.isFinished -> ActiveTimer(
                    id = timerId,
                    label = label,
                    totalSeconds = totalSeconds,
                    remainingSeconds = totalSeconds,
                    isRunning = true,
                    isFinished = false
                )
                else -> existing.copy(isRunning = !existing.isRunning)
            }
            map + (timerId to updated)
        }
        ensureTickerRunning()
    }

    fun resetTimer(timerId: String, label: String, totalSeconds: Int) {
        _activeTimers.update { map ->
            map + (timerId to ActiveTimer(
                id = timerId,
                label = label,
                totalSeconds = totalSeconds,
                remainingSeconds = totalSeconds,
                isRunning = false,
                isFinished = false
            ))
        }
    }

    fun removeTimer(timerId: String) {
        _activeTimers.update { it - timerId }
    }

    private fun ensureTickerRunning() {
        if (timerTickerJob?.isActive == true) return
        timerTickerJob = viewModelScope.launch {
            while (true) {
                delay(1_000L)
                val current = _activeTimers.value
                if (current.values.none { it.isRunning }) {
                    break
                }
                var finishedLabels = emptyList<String>()
                val nextMap = current.mapValues { (_, timer) ->
                    if (!timer.isRunning) {
                        timer
                    } else if (timer.remainingSeconds <= 1) {
                        finishedLabels = finishedLabels + timer.label
                        timer.copy(remainingSeconds = 0, isRunning = false, isFinished = true)
                    } else {
                        timer.copy(remainingSeconds = timer.remainingSeconds - 1)
                    }
                }
                _activeTimers.value = nextMap
                if (finishedLabels.isNotEmpty()) {
                    playTimerChime()
                    if (voiceState.value.autoReadEnabled) {
                        val lang = voiceState.value.language
                        val prefix = LocalizedCookingContent.uiStrings(lang).timerDoneSpeechPrefix
                        voiceCoach.speak("$prefix ${finishedLabels.joinToString(", ")}!")
                    }
                }
            }
        }
    }

    fun readStepAloud(recipe: Recipe, stepIndex: Int) {
        val safeIdx = stepIndex.coerceIn(0, (recipe.steps.size - 1).coerceAtLeast(0))
        val step = recipe.steps[safeIdx]
        val lang = voiceState.value.language
        voiceCoach.speak(buildStepSpeechText(recipe.id, step, recipe.steps.size, lang))
    }

    fun speakText(text: String) {
        voiceCoach.speak(text)
    }

    fun stopVoiceSession() {
        voiceCoach.stopSpeaking()
        voiceCoach.stopListening()
    }

    fun toggleAutoRead() {
        voiceCoach.setAutoReadEnabled(!voiceState.value.autoReadEnabled)
    }

    fun toggleHandsFreeListening() {
        if (voiceState.value.isListening) {
            voiceCoach.stopListening()
        } else {
            voiceCoach.startListening()
        }
    }

    fun reportMicPermissionDenied() {
        voiceCoach.setStatusNote("Microphone permission denied — you can still use Read Aloud for spoken guidance.")
    }

    private fun handleVoiceCommand(command: VoiceCommand) {
        val session = _cookSession.value
        val recipe = CookingCatalog.recipes.find { it.id == session.recipeId } ?: return
        val safeIdx = session.currentStepIndex.coerceIn(0, (recipe.steps.size - 1).coerceAtLeast(0))
        val currentStep = recipe.steps[safeIdx]

        when (command) {
            VoiceCommand.NEXT_STEP -> {
                if (safeIdx < recipe.steps.lastIndex) {
                    goToStep(safeIdx + 1, recipe.steps.size)
                } else {
                    completeCooking(recipe.id)
                    voiceCoach.speak("Great job! ${recipe.title} is ready to plate and serve.")
                }
            }
            VoiceCommand.PREVIOUS_STEP -> {
                if (safeIdx > 0) {
                    goToStep(safeIdx - 1, recipe.steps.size)
                } else {
                    readStepAloud(recipe, 0)
                }
            }
            VoiceCommand.REPEAT_STEP -> {
                readStepAloud(recipe, safeIdx)
            }
            VoiceCommand.TOGGLE_TIMER -> {
                val secs = currentStep.timerSeconds
                if (secs != null) {
                    val timerId = "step_${recipe.id}_${currentStep.stepNumber}"
                    startOrToggleTimer(timerId, currentStep.timerLabel, secs)
                    val runningNow = _activeTimers.value[timerId]?.isRunning == true
                    voiceCoach.speak(if (runningNow) "Timer started." else "Timer paused.")
                } else {
                    voiceCoach.speak("There is no timer on this step.")
                }
            }
            VoiceCommand.READ_RESCUE -> {
                _voiceUiEvents.tryEmit(VoiceCommand.READ_RESCUE)
                val tips = currentStep.rescueTips
                if (tips.isNotEmpty()) {
                    val spokenFix = tips.joinToString(". ") { "${it.problem} ${it.fix}" }
                    voiceCoach.speak(spokenFix)
                } else {
                    voiceCoach.speak("Watch for: ${currentStep.sensoryCue}")
                }
            }
            VoiceCommand.SHOW_INGREDIENTS -> {
                _voiceUiEvents.tryEmit(VoiceCommand.SHOW_INGREDIENTS)
            }
        }
    }

    private fun playTimerChime() {
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 80)
            toneGen.startTone(ToneGenerator.TONE_PROP_BEEP2, 350)
            viewModelScope.launch {
                delay(500L)
                toneGen.release()
            }
        } catch (_: Exception) {
            // Ignore audio focus restrictions on headless/emulated audio devices
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerTickerJob?.cancel()
        voiceCoach.shutdown()
    }
}
