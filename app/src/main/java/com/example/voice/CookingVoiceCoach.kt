package com.example.voice

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.data.LocalizedCookingContent
import com.example.model.AppLanguage
import com.example.model.CookStep
import com.example.model.HeatLevel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale
import java.util.UUID

enum class VoiceCommand {
    NEXT_STEP,
    PREVIOUS_STEP,
    REPEAT_STEP,
    TOGGLE_TIMER,
    READ_RESCUE,
    SHOW_INGREDIENTS
}

data class VoiceUiState(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val isTtsReady: Boolean = false,
    val isSpeaking: Boolean = false,
    val autoReadEnabled: Boolean = true,
    val isSpeechRecognitionSupported: Boolean = false,
    val isListening: Boolean = false,
    val lastHeardText: String? = null,
    val statusNote: String? = null
)

fun parseVoiceCommand(spoken: String): VoiceCommand? {
    val text = spoken.trim().lowercase(Locale.ROOT)
    if (text.isEmpty()) return null
    return when {
        listOf("next", "forward", "continue", "आगे", "अगला", "पुढे", "पुढील", "siguiente", "avanzar", "suivant").any { it in text } ->
            VoiceCommand.NEXT_STEP
        listOf("back", "previous", "पीछे", "पिछला", "मागे", "atrás", "anterior", "retour", "précédent").any { it in text } ->
            VoiceCommand.PREVIOUS_STEP
        listOf("repeat", "again", "read", "दोहरा", "सुनें", "पुन्हा", "ऐका", "repetir", "otra vez", "répéter", "relire").any { it in text } ->
            VoiceCommand.REPEAT_STEP
        listOf("timer", "start", "pause", "stop", "टाइमर", "शुरू", "रोक", "टायमर", "वेळ", "temporizador", "iniciar", "pausar", "minuteur", "démarrer").any { it in text } ->
            VoiceCommand.TOGGLE_TIMER
        listOf("help", "rescue", "wrong", "मदद", "बचाव", "मदत", "ayuda", "aide").any { it in text } ->
            VoiceCommand.READ_RESCUE
        listOf("ingredient", "items", "सामग्री", "साहित्य", "ingredientes", "ingrédients").any { it in text } ->
            VoiceCommand.SHOW_INGREDIENTS
        else -> null
    }
}

fun buildStepSpeechText(
    recipeId: String,
    step: CookStep,
    totalSteps: Int,
    language: AppLanguage = AppLanguage.ENGLISH
): String {
    val localized = LocalizedCookingContent.localizedStep(recipeId, step, language)
    val heatLabel = LocalizedCookingContent.heatLabel(step.heatLevel, language)
    return when (language) {
        AppLanguage.ENGLISH -> {
            val heatPhrase = if (step.heatLevel == HeatLevel.NONE) "No stove heat needed." else "Set heat to $heatLabel."
            "Step ${step.stepNumber} of $totalSteps: ${localized.title}. $heatPhrase ${localized.instruction} Watch for: ${localized.sensoryCue}"
        }
        AppLanguage.HINDI -> {
            val heatPhrase = if (step.heatLevel == HeatLevel.NONE) "गैस की जरूरत नहीं है।" else "आंच $heatLabel रखें।"
            "चरण ${step.stepNumber} का $totalSteps: ${localized.title}। $heatPhrase ${localized.instruction} ध्यान दें: ${localized.sensoryCue}"
        }
        AppLanguage.MARATHI -> {
            val heatPhrase = if (step.heatLevel == HeatLevel.NONE) "गॅसची गरज नाही." else "आच $heatLabel ठेवा."
            "पायरी ${step.stepNumber} पैकी $totalSteps: ${localized.title}. $heatPhrase ${localized.instruction} लक्ष द्या: ${localized.sensoryCue}"
        }
        AppLanguage.SPANISH -> {
            val heatPhrase = if (step.heatLevel == HeatLevel.NONE) "Sin fuego." else "Usa $heatLabel."
            "Paso ${step.stepNumber} de $totalSteps: ${localized.title}. $heatPhrase ${localized.instruction} Fíjate en: ${localized.sensoryCue}"
        }
        AppLanguage.FRENCH -> {
            val heatPhrase = if (step.heatLevel == HeatLevel.NONE) "Hors du feu." else "Réglez sur $heatLabel."
            "Étape ${step.stepNumber} sur $totalSteps : ${localized.title}. $heatPhrase ${localized.instruction} Observez : ${localized.sensoryCue}"
        }
    }
}

class CookingVoiceCoach(
    private val context: Context,
    private val onCommandRecognized: (VoiceCommand) -> Unit
) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val _state = MutableStateFlow(
        VoiceUiState(
            isSpeechRecognitionSupported = SpeechRecognizer.isRecognitionAvailable(context)
        )
    )
    val state: StateFlow<VoiceUiState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var pendingUtterance: String? = null
    private var speechRecognizer: SpeechRecognizer? = null

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val engine = tts ?: return@TextToSpeech
                    val targetLang = _state.value.language
                    val langResult = engine.setLanguage(targetLang.locale)
                    val available = langResult != TextToSpeech.LANG_MISSING_DATA &&
                        langResult != TextToSpeech.LANG_NOT_SUPPORTED
                    if (!available) {
                        engine.setLanguage(Locale.US)
                    }
                    engine.setSpeechRate(0.95f)
                    engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _state.update { it.copy(isSpeaking = true, statusNote = null) }
                        }

                        override fun onDone(utteranceId: String?) {
                            _state.update { it.copy(isSpeaking = false) }
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            _state.update { it.copy(isSpeaking = false) }
                        }
                    })
                    _state.update {
                        it.copy(
                            isTtsReady = true,
                            statusNote = if (available) null else "${targetLang.englishName} voice pack not installed on device — using default voice."
                        )
                    }
                    val queued = pendingUtterance
                    if (queued != null) {
                        pendingUtterance = null
                        speak(queued)
                    }
                } else {
                    _state.update {
                        it.copy(
                            isTtsReady = false,
                            statusNote = "Text-to-speech engine unavailable on this device"
                        )
                    }
                }
            }
        } catch (_: Exception) {
            _state.update {
                it.copy(
                    isTtsReady = false,
                    statusNote = "Voice guidance unavailable on this device"
                )
            }
        }
    }

    fun setLanguage(language: AppLanguage) {
        _state.update { it.copy(language = language) }
        val engine = tts ?: return
        if (_state.value.isTtsReady) {
            val result = engine.setLanguage(language.locale)
            val supported = result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED
            if (!supported) {
                engine.setLanguage(Locale.US)
                _state.update {
                    it.copy(statusNote = "${language.englishName} voice pack not installed — using fallback voice.")
                }
            } else {
                _state.update { it.copy(statusNote = null) }
            }
        }
    }

    fun setAutoReadEnabled(enabled: Boolean) {
        _state.update { it.copy(autoReadEnabled = enabled) }
        if (!enabled) {
            stopSpeaking()
        }
    }

    fun speak(text: String) {
        if (text.isBlank()) return
        val engine = tts
        if (engine == null || !_state.value.isTtsReady) {
            pendingUtterance = text
            return
        }
        val utteranceId = UUID.randomUUID().toString()
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stopSpeaking() {
        pendingUtterance = null
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        _state.update { it.copy(isSpeaking = false) }
    }

    fun startListening() {
        mainHandler.post {
            if (!SpeechRecognizer.isRecognitionAvailable(context)) {
                _state.update {
                    it.copy(
                        isSpeechRecognitionSupported = false,
                        isListening = false,
                        statusNote = "Hands-free mic service unavailable — use Read Aloud for voice guidance."
                    )
                }
                return@post
            }
            stopSpeaking()
            try {
                speechRecognizer?.destroy()
                val recognizer = SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
                recognizer.setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        _state.update {
                            it.copy(
                                isListening = true,
                                statusNote = "Listening... say Next, Back, Repeat, Timer, or Help"
                            )
                        }
                    }

                    override fun onBeginningOfSpeech() {}
                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}
                    override fun onEndOfSpeech() {
                        _state.update { it.copy(isListening = false) }
                    }

                    override fun onError(error: Int) {
                        val msg = when (error) {
                            SpeechRecognizer.ERROR_NO_MATCH,
                            SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "Didn't catch that — tap Mic to try again."
                            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission needed for hands-free commands."
                            else -> "Voice listener paused — tap Mic to retry."
                        }
                        _state.update { it.copy(isListening = false, statusNote = msg) }
                    }

                    override fun onResults(results: Bundle?) {
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val spoken = matches?.firstOrNull().orEmpty()
                        val command = parseVoiceCommand(spoken)
                        _state.update {
                            it.copy(
                                isListening = false,
                                lastHeardText = spoken.ifBlank { null },
                                statusNote = if (command == null && spoken.isNotBlank()) {
                                    "Heard \"$spoken\" — try Next, Back, Repeat, Timer, or Help"
                                } else {
                                    null
                                }
                            )
                        }
                        if (command != null) {
                            onCommandRecognized(command)
                        }
                    }

                    override fun onPartialResults(partialResults: Bundle?) {}
                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })
                val activeLang = _state.value.language
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, activeLang.bcp47Tag)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, activeLang.bcp47Tag)
                    putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, false)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                }
                speechRecognizer = recognizer
                recognizer.startListening(intent)
            } catch (_: Exception) {
                _state.update {
                    it.copy(
                        isListening = false,
                        statusNote = "Could not start microphone on this device."
                    )
                }
            }
        }
    }

    fun stopListening() {
        mainHandler.post {
            try {
                speechRecognizer?.stopListening()
                speechRecognizer?.cancel()
            } catch (_: Exception) {
            }
            _state.update { it.copy(isListening = false) }
        }
    }

    fun setStatusNote(note: String?) {
        _state.update { it.copy(statusNote = note) }
    }

    fun shutdown() {
        stopSpeaking()
        mainHandler.post {
            try {
                speechRecognizer?.destroy()
                speechRecognizer = null
            } catch (_: Exception) {
            }
        }
        try {
            tts?.shutdown()
            tts = null
        } catch (_: Exception) {
        }
    }
}
