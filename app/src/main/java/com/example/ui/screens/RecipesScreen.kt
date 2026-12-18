package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CookingCatalog
import com.example.data.LocalizedCookingContent
import com.example.data.UserKitchenProgress
import com.example.model.MealType
import com.example.model.Recipe
import com.example.model.SkillLevel
import com.example.ui.components.LanguageSelectorButton
import com.example.ui.components.RecipeArtwork

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RecipesScreen(
    progress: UserKitchenProgress,
    selectedLevel: SkillLevel?,
    selectedMealType: MealType?,
    searchQuery: String,
    onSelectLevel: (SkillLevel?) -> Unit,
    onSelectMealType: (MealType?) -> Unit,
    onSearchChange: (String) -> Unit,
    onOpenLanguagePicker: () -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenRecipe: (Recipe) -> Unit,
    modifier: Modifier = Modifier
) {
    var favoritesOnly by remember { mutableStateOf(false) }
    val lang = progress.selectedLanguage
    val strings = LocalizedCookingContent.uiStrings(lang)

    val filteredRecipes = remember(
        selectedLevel,
        selectedMealType,
        searchQuery,
        favoritesOnly,
        progress.favoriteRecipeIds,
        lang
    ) {
        CookingCatalog.recipes.filter { recipe ->
            val matchesLevel = selectedLevel == null || recipe.level == selectedLevel
            val matchesMealType = selectedMealType == null || recipe.mealType == selectedMealType
            val matchesFav = !favoritesOnly || recipe.id in progress.favoriteRecipeIds
            val q = searchQuery.trim().lowercase()
            val locTitle = LocalizedCookingContent.localizedTitle(recipe, lang).lowercase()
            val locSubtitle = LocalizedCookingContent.localizedSubtitle(recipe, lang).lowercase()
            val locMeal = LocalizedCookingContent.mealTypeLabel(recipe.mealType, lang).lowercase()
            val matchesSearch = q.isEmpty() ||
                recipe.title.lowercase().contains(q) ||
                locTitle.contains(q) ||
                recipe.subtitle.lowercase().contains(q) ||
                locSubtitle.contains(q) ||
                recipe.mealType.label.lowercase().contains(q) ||
                locMeal.contains(q) ||
                recipe.skillTags.any { it.lowercase().contains(q) } ||
                recipe.ingredients.any {
                    it.name.lowercase().contains(q) || it.prepNote.lowercase().contains(q)
                }
            matchesLevel && matchesMealType && matchesFav && matchesSearch
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.recipesTitle,
                                style = MaterialTheme.typography.headlineLarge
                            )
                            Text(
                                text = strings.recipesSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.size(8.dp))
                        LanguageSelectorButton(
                            currentLanguage = lang,
                            onClick = onOpenLanguagePicker
                        )
                    }
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("recipe_search_input"),
                        placeholder = { Text(strings.searchPlaceholder, maxLines = 1) },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp)
                    )
                }
            }

            // Meal Type & Saved Filter Row
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedMealType == null && selectedLevel == null && !favoritesOnly,
                            onClick = {
                                favoritesOnly = false
                                onSelectMealType(null)
                                onSelectLevel(null)
                            },
                            label = { Text("${strings.allFilter} (${CookingCatalog.recipes.size})") },
                            modifier = Modifier.testTag("filter_all_recipes")
                        )
                    }
                    items(MealType.entries) { mealType ->
                        FilterChip(
                            selected = selectedMealType == mealType && !favoritesOnly,
                            onClick = {
                                favoritesOnly = false
                                onSelectMealType(if (selectedMealType == mealType) null else mealType)
                            },
                            label = { Text(LocalizedCookingContent.mealTypeLabel(mealType, lang)) },
                            modifier = Modifier.testTag("filter_meal_${mealType.name.lowercase()}")
                        )
                    }
                    item {
                        FilterChip(
                            selected = favoritesOnly,
                            onClick = { favoritesOnly = !favoritesOnly },
                            label = { Text(strings.savedFilter) },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (favoritesOnly) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        )
                    }
                }
            }

            // Skill Level Filter Row
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SkillLevel.entries) { level ->
                        FilterChip(
                            selected = selectedLevel == level,
                            onClick = {
                                onSelectLevel(if (selectedLevel == level) null else level)
                            },
                            label = { Text(level.shortLabel) }
                        )
                    }
                }
            }

            if (filteredRecipes.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 24.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(36.dp)
                            )
                            Text(
                                text = "No matching dishes yet",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Try clearing filters or searching for eggs, garlic, pasta, breakfast, lunch, or dinner.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(filteredRecipes, key = { it.id }) { recipe ->
                    val isDone = recipe.id in progress.completedRecipeIds
                    val isFav = recipe.id in progress.favoriteRecipeIds
                    val title = LocalizedCookingContent.localizedTitle(recipe, lang)
                    val subtitle = LocalizedCookingContent.localizedSubtitle(recipe, lang)
                    val mealLabel = LocalizedCookingContent.mealTypeLabel(recipe.mealType, lang)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .clickable { onOpenRecipe(recipe) }
                            .testTag("recipe_card_${recipe.id}"),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(170.dp)
                            ) {
                                RecipeArtwork(
                                    recipe = recipe,
                                    modifier = Modifier.fillMaxSize()
                                )
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(12.dp)
                                ) {
                                    Text(
                                        text = "${recipe.level.shortLabel} · $mealLabel",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(8.dp)
                                ) {
                                    IconButton(onClick = { onToggleFavorite(recipe.id) }) {
                                        Icon(
                                            imageVector = if (isFav) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                            contentDescription = if (isFav) "Remove from saved" else "Save recipe",
                                            tint = if (isFav) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.titleLarge,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isDone) {
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = MaterialTheme.colorScheme.secondaryContainer
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.CheckCircle,
                                                    contentDescription = "Cooked",
                                                    tint = MaterialTheme.colorScheme.secondary,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                                Text(
                                                    text = "Cooked",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                                )
                                            }
                                        }
                                    }
                                }
                                Text(
                                    text = subtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                    ) {
                                        Text(
                                            text = mealLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = MaterialTheme.colorScheme.surfaceContainerLow
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Schedule,
                                                contentDescription = null,
                                                modifier = Modifier.size(14.dp),
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = "${recipe.totalMinutes} min",
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        }
                                    }
                                    recipe.skillTags.forEach { tag ->
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = MaterialTheme.colorScheme.surfaceContainerLow
                                        ) {
                                            Text(
                                                text = tag,
                                                style = MaterialTheme.typography.labelSmall,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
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

