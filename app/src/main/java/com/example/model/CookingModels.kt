package com.example.model

import androidx.annotation.DrawableRes
import java.util.Locale

enum class AppLanguage(
    val code: String,
    val bcp47Tag: String,
    val nativeName: String,
    val englishName: String,
    val locale: Locale
) {
    ENGLISH("en", "en-US", "English", "English", Locale.US),
    HINDI("hi", "hi-IN", "हिन्दी", "Hindi", Locale("hi", "IN")),
    MARATHI("mr", "mr-IN", "मराठी", "Marathi", Locale("mr", "IN")),
    SPANISH("es", "es-ES", "Español", "Spanish", Locale("es", "ES")),
    FRENCH("fr", "fr-FR", "Français", "French", Locale("fr", "FR"));

    companion object {
        fun fromCode(code: String?): AppLanguage {
            return entries.find { it.code == code } ?: ENGLISH
        }
    }
}

enum class MealType(val label: String) {
    BREAKFAST("Breakfast"),
    LUNCH("Lunch"),
    DINNER("Dinner")
}

enum class SkillLevel(val label: String, val shortLabel: String, val order: Int) {
    LEVEL_1_FIRST_STEPS("Level 1 · First Steps", "Level 1", 1),
    LEVEL_2_PAN_BASICS("Level 2 · Pan & Knife", "Level 2", 2),
    LEVEL_3_ONE_PAN_MEALS("Level 3 · Full Meals", "Level 3", 3)
}

enum class HeatLevel(val label: String, val burnerHint: String, val levelIndex: Int) {
    NONE("No Heat", "Prep off the stove", 0),
    LOW("Low Heat", "Dial 2–3 / 10 · Gentle warmth", 1),
    MEDIUM_LOW("Med-Low", "Dial 3–4 / 10 · Soft simmer", 2),
    MEDIUM("Medium", "Dial 5 / 10 · Steady sizzle", 3),
    MEDIUM_HIGH("Med-High", "Dial 7 / 10 · Crisp sear", 4),
    HIGH("High Heat", "Dial 9–10 / 10 · Rapid boil", 5),
    OVEN_400("Oven 400°F", "205°C · Center rack", 4)
}

enum class RecipeVisualStyle {
    EGGS,
    PASTA,
    STIRFRY,
    SALMON,
    SOUP,
    CRISPY_RICE
}

data class Ingredient(
    val id: String,
    val name: String,
    val baseAmount: Double,
    val unit: String,
    val prepNote: String = ""
)

data class RescueTip(
    val problem: String,
    val fix: String
)

enum class StepVisualType {
    WHISK_EGGS,
    MELT_BUTTER,
    FOLD_CURDS,
    CARRYOVER_REST,
    BOIL_WATER_SLICE,
    BOIL_PASTA,
    TOAST_GARLIC,
    EMULSIFY_SAUCE,
    PREP_CHICKEN_SAUCE,
    SEAR_CHICKEN,
    STEAM_BROCCOLI,
    GLAZE_BUBBLE,
    WARM_RICE,
    OIL_SHIMMER_TEST,
    LACY_FRIED_EGG,
    ROAST_POTATOES,
    PREP_SALMON,
    ROAST_TOGETHER,
    SIMMER_SOUP,
    TOAST_GRILLED_CHEESE,
    GARNISH_SERVE
}

data class CookStep(
    val stepNumber: Int,
    val title: String,
    val instruction: String,
    val sensoryCue: String,
    val heatLevel: HeatLevel,
    val visualType: StepVisualType,
    val timerSeconds: Int? = null,
    val timerLabel: String = "",
    val whyItMatters: String,
    val rescueTips: List<RescueTip> = emptyList()
)

data class Recipe(
    val id: String,
    val title: String,
    val subtitle: String,
    val mealType: MealType,
    val level: SkillLevel,
    val totalMinutes: Int,
    val baseServings: Int,
    val skillTags: List<String>,
    val equipmentNeeded: List<String>,
    val whyStartHere: String,
    @DrawableRes val imageResId: Int?,
    val visualStyle: RecipeVisualStyle,
    val commonMistake: String,
    val ingredients: List<Ingredient>,
    val steps: List<CookStep>
)

enum class SkillDiagramType {
    CLAW_GRIP,
    HEAT_SPECTRUM,
    OIL_SHIMMER,
    FLAVOR_BALANCE,
    DONENESS_SAFE,
    PANTRY_SWAPS
}

data class SkillStep(
    val title: String,
    val detail: String,
    val cue: String
)

data class SkillLesson(
    val id: String,
    val title: String,
    val tagline: String,
    val readMinutes: Int,
    val diagramType: SkillDiagramType,
    val keyTakeaway: String,
    val steps: List<SkillStep>,
    val proTip: String
)

data class SubstitutionItem(
    val id: String,
    val missingIngredient: String,
    val swapWith: String,
    val ratio: String,
    val bestFor: String,
    val category: String
)

data class StarterTool(
    val id: String,
    val name: String,
    val whyYouNeedIt: String,
    val budgetTip: String
)

data class ConversionStaple(
    val id: String,
    val name: String,
    val gramsPerCup: Double
)

data class ActiveTimer(
    val id: String,
    val label: String,
    val totalSeconds: Int,
    val remainingSeconds: Int,
    val isRunning: Boolean,
    val isFinished: Boolean = false
)

fun formatQuantity(amount: Double): String {
    if (amount <= 0.0) return "to taste"
    val whole = amount.toInt()
    val frac = amount - whole
    val fracStr = when {
        frac < 0.08 -> ""
        frac < 0.20 -> "⅛"
        frac < 0.30 -> "¼"
        frac < 0.42 -> "⅓"
        frac < 0.62 -> "½"
        frac < 0.71 -> "⅔"
        frac < 0.88 -> "¾"
        else -> return "${whole + 1}"
    }
    return when {
        whole == 0 && fracStr.isNotEmpty() -> fracStr
        fracStr.isEmpty() -> "$whole"
        else -> "$whole$fracStr"
    }
}

fun formatDuration(seconds: Int): String {
    val safe = seconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}
