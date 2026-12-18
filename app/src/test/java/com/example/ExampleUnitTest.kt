package com.example

import com.example.data.CookingCatalog
import com.example.data.LocalizedCookingContent
import com.example.model.AppLanguage
import com.example.model.MealType
import com.example.model.formatDuration
import com.example.model.formatQuantity
import com.example.voice.VoiceCommand
import com.example.voice.buildStepSpeechText
import com.example.voice.parseVoiceCommand
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun quantityFormatting_handlesFractionsAndWholeNumbers() {
        assertEquals("½", formatQuantity(0.5))
        assertEquals("1½", formatQuantity(1.5))
        assertEquals("¼", formatQuantity(0.25))
        assertEquals("2", formatQuantity(2.0))
        assertEquals("to taste", formatQuantity(0.0))
    }

    @Test
    fun durationFormatting_formatsMinutesAndSeconds() {
        assertEquals("00:00", formatDuration(0))
        assertEquals("02:00", formatDuration(120))
        assertEquals("08:05", formatDuration(485))
    }

    @Test
    fun catalog_hasValidRecipesMealTypesAndSkills() {
        assertTrue(CookingCatalog.recipes.size >= 6)
        assertTrue(CookingCatalog.skillLessons.size >= 6)
        val mealTypes = CookingCatalog.recipes.map { it.mealType }.toSet()
        assertTrue(MealType.BREAKFAST in mealTypes)
        assertTrue(MealType.LUNCH in mealTypes)
        assertTrue(MealType.DINNER in mealTypes)
        CookingCatalog.recipes.forEach { recipe ->
            assertTrue("Recipe ${recipe.id} should have steps", recipe.steps.isNotEmpty())
            assertTrue("Recipe ${recipe.id} should have ingredients", recipe.ingredients.isNotEmpty())
        }
    }

    @Test
    fun voiceCommandParser_matchesMultiLanguageCommands() {
        // English
        assertEquals(VoiceCommand.NEXT_STEP, parseVoiceCommand("next step please"))
        assertEquals(VoiceCommand.PREVIOUS_STEP, parseVoiceCommand("go back"))
        assertEquals(VoiceCommand.REPEAT_STEP, parseVoiceCommand("repeat that"))
        assertEquals(VoiceCommand.TOGGLE_TIMER, parseVoiceCommand("start timer"))
        assertEquals(VoiceCommand.READ_RESCUE, parseVoiceCommand("help something is burning"))
        assertEquals(VoiceCommand.SHOW_INGREDIENTS, parseVoiceCommand("show ingredients"))
        // Hindi & Marathi
        assertEquals(VoiceCommand.NEXT_STEP, parseVoiceCommand("आगे चलो"))
        assertEquals(VoiceCommand.PREVIOUS_STEP, parseVoiceCommand("मागे जा"))
        assertEquals(VoiceCommand.TOGGLE_TIMER, parseVoiceCommand("टाइमर शुरू"))
        // Spanish & French
        assertEquals(VoiceCommand.NEXT_STEP, parseVoiceCommand("siguiente paso"))
        assertEquals(VoiceCommand.REPEAT_STEP, parseVoiceCommand("répéter s'il vous plaît"))
        assertEquals(VoiceCommand.READ_RESCUE, parseVoiceCommand("ayuda por favor"))

        assertNull(parseVoiceCommand("hello kitchen"))
    }

    @Test
    fun stepSpeechText_includesLocalizedTitleAndSensoryCue() {
        val recipe = CookingCatalog.recipes.first()
        val firstStep = recipe.steps.first()

        val enSpeech = buildStepSpeechText(recipe.id, firstStep, recipe.steps.size, AppLanguage.ENGLISH)
        assertTrue(enSpeech.contains(firstStep.title))
        assertTrue(enSpeech.contains(firstStep.sensoryCue))

        val hiStep = LocalizedCookingContent.localizedStep(recipe.id, firstStep, AppLanguage.HINDI)
        val hiSpeech = buildStepSpeechText(recipe.id, firstStep, recipe.steps.size, AppLanguage.HINDI)
        assertTrue(hiSpeech.contains(hiStep.title))
        assertTrue(hiSpeech.contains(hiStep.sensoryCue))

        val esStep = LocalizedCookingContent.localizedStep(recipe.id, firstStep, AppLanguage.SPANISH)
        val esSpeech = buildStepSpeechText(recipe.id, firstStep, recipe.steps.size, AppLanguage.SPANISH)
        assertTrue(esSpeech.contains(esStep.title))
        assertTrue(esSpeech.contains(esStep.sensoryCue))
    }
}

