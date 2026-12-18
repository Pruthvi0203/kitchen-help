package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.cookingDataStore: DataStore<Preferences> by preferencesDataStore(name = "firstpan_progress")

data class UserKitchenProgress(
    val completedRecipeIds: Set<String> = emptySet(),
    val masteredSkillIds: Set<String> = emptySet(),
    val ownedToolIds: Set<String> = emptySet(),
    val favoriteRecipeIds: Set<String> = emptySet(),
    val selectedLanguage: AppLanguage = AppLanguage.ENGLISH
)

class ProgressPreferencesRepository(private val context: Context) {

    private object Keys {
        val COMPLETED_RECIPES = stringSetPreferencesKey("completed_recipes")
        val MASTERED_SKILLS = stringSetPreferencesKey("mastered_skills")
        val OWNED_TOOLS = stringSetPreferencesKey("owned_tools")
        val FAVORITE_RECIPES = stringSetPreferencesKey("favorite_recipes")
        val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
    }

    val progressFlow: Flow<UserKitchenProgress> = context.cookingDataStore.data.map { prefs ->
        UserKitchenProgress(
            completedRecipeIds = prefs[Keys.COMPLETED_RECIPES] ?: emptySet(),
            masteredSkillIds = prefs[Keys.MASTERED_SKILLS] ?: emptySet(),
            ownedToolIds = prefs[Keys.OWNED_TOOLS] ?: emptySet(),
            favoriteRecipeIds = prefs[Keys.FAVORITE_RECIPES] ?: emptySet(),
            selectedLanguage = AppLanguage.fromCode(prefs[Keys.SELECTED_LANGUAGE])
        )
    }

    suspend fun markRecipeCompleted(recipeId: String) {
        context.cookingDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_RECIPES] ?: emptySet()
            prefs[Keys.COMPLETED_RECIPES] = current + recipeId
        }
    }

    suspend fun toggleSkillMastered(skillId: String) {
        context.cookingDataStore.edit { prefs ->
            val current = prefs[Keys.MASTERED_SKILLS] ?: emptySet()
            prefs[Keys.MASTERED_SKILLS] = if (skillId in current) current - skillId else current + skillId
        }
    }

    suspend fun toggleToolOwned(toolId: String) {
        context.cookingDataStore.edit { prefs ->
            val current = prefs[Keys.OWNED_TOOLS] ?: emptySet()
            prefs[Keys.OWNED_TOOLS] = if (toolId in current) current - toolId else current + toolId
        }
    }

    suspend fun toggleFavoriteRecipe(recipeId: String) {
        context.cookingDataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITE_RECIPES] ?: emptySet()
            prefs[Keys.FAVORITE_RECIPES] = if (recipeId in current) current - recipeId else current + recipeId
        }
    }

    suspend fun setSelectedLanguage(language: AppLanguage) {
        context.cookingDataStore.edit { prefs ->
            prefs[Keys.SELECTED_LANGUAGE] = language.code
        }
    }
}
