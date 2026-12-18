package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.CookingCatalog
import com.example.data.LocalizedCookingContent
import com.example.ui.components.FloatingActiveTimersBar
import com.example.ui.components.LanguagePickerSheet
import com.example.ui.screens.CookModeScreen
import com.example.ui.screens.HelperScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.RecipeDetailScreen
import com.example.ui.screens.RecipesScreen
import com.example.ui.screens.SkillDetailScreen
import com.example.ui.screens.SkillsScreen
import com.example.ui.state.CookingViewModel
import com.example.ui.theme.FirstPanTheme

object AppRoutes {
    const val HOME = "home"
    const val RECIPES = "recipes"
    const val SKILLS = "skills"
    const val HELPER = "helper"
    const val RECIPE_DETAIL = "recipe_detail/{recipeId}"
    const val COOK_MODE = "cook_mode/{recipeId}"
    const val SKILL_DETAIL = "skill_detail/{skillId}"

    fun recipeDetail(recipeId: String) = "recipe_detail/$recipeId"
    fun cookMode(recipeId: String) = "cook_mode/$recipeId"
    fun skillDetail(skillId: String) = "skill_detail/$skillId"
}

private enum class TopTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(AppRoutes.HOME, "Start", Icons.Filled.Home, Icons.Outlined.Home),
    RECIPES(AppRoutes.RECIPES, "Recipes", Icons.Filled.RestaurantMenu, Icons.Outlined.RestaurantMenu),
    SKILLS(AppRoutes.SKILLS, "Basics", Icons.Filled.AutoStories, Icons.Outlined.AutoStories),
    HELPER(AppRoutes.HELPER, "Helper", Icons.Filled.Build, Icons.Outlined.Build)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstPanTheme {
                FirstPanApp()
            }
        }
    }
}

@Composable
fun FirstPanApp(viewModel: CookingViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val selectedLevel by viewModel.selectedLevelFilter.collectAsStateWithLifecycle()
    val selectedMealType by viewModel.selectedMealTypeFilter.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val cookSession by viewModel.cookSession.collectAsStateWithLifecycle()
    val activeTimers by viewModel.activeTimers.collectAsStateWithLifecycle()
    val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()

    var showLanguageSheet by remember { mutableStateOf(false) }
    val strings = LocalizedCookingContent.uiStrings(progress.selectedLanguage)

    val navigateToRecipes = {
        navController.navigate(AppRoutes.RECIPES) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val isTopTab = currentRoute in TopTab.entries.map { it.route }
    val showFloatingTimers = currentRoute?.startsWith("cook_mode") != true && activeTimers.isNotEmpty()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 680.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (isTopTab && !useRail) {
                    Column {
                        if (showFloatingTimers) {
                            FloatingActiveTimersBar(
                                timers = activeTimers.values.toList(),
                                onToggle = { timer ->
                                    viewModel.startOrToggleTimer(timer.id, timer.label, timer.totalSeconds)
                                },
                                onDismiss = { timer -> viewModel.removeTimer(timer.id) }
                            )
                        }
                        NavigationBar {
                            TopTab.entries.forEach { tab ->
                                val selected = currentRoute == tab.route
                                val tabLabel = when (tab) {
                                    TopTab.HOME -> strings.navStart
                                    TopTab.RECIPES -> strings.navRecipes
                                    TopTab.SKILLS -> strings.navBasics
                                    TopTab.HELPER -> strings.navHelper
                                }
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = {
                                        navController.navigate(tab.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tabLabel
                                        )
                                    },
                                    label = { Text(tabLabel) },
                                    modifier = Modifier.testTag("nav_tab_${tab.route}")
                                )
                            }
                        }
                    }
                } else if (showFloatingTimers) {
                    FloatingActiveTimersBar(
                        timers = activeTimers.values.toList(),
                        onToggle = { timer ->
                            viewModel.startOrToggleTimer(timer.id, timer.label, timer.totalSeconds)
                        },
                        onDismiss = { timer -> viewModel.removeTimer(timer.id) }
                    )
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isTopTab && useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        Spacer(modifier = Modifier.weight(0.15f))
                        TopTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.route
                            val tabLabel = when (tab) {
                                TopTab.HOME -> strings.navStart
                                TopTab.RECIPES -> strings.navRecipes
                                TopTab.SKILLS -> strings.navBasics
                                TopTab.HELPER -> strings.navHelper
                            }
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tabLabel
                                    )
                                },
                                label = { Text(tabLabel) }
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = AppRoutes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(AppRoutes.HOME) {
                        HomeScreen(
                            progress = progress,
                            dailyTip = viewModel.dailyTip,
                            searchQuery = searchQuery,
                            onSearchQueryChange = viewModel::setSearchQuery,
                            onSubmitSearch = { query ->
                                viewModel.setSearchQuery(query)
                                viewModel.setMealTypeFilter(null)
                                navigateToRecipes()
                            },
                            onSelectQuickMealType = { mealType ->
                                viewModel.setMealTypeFilter(mealType)
                                viewModel.setSearchQuery("")
                                navigateToRecipes()
                            },
                            onOpenLanguagePicker = { showLanguageSheet = true },
                            onOpenRecipe = { recipe ->
                                viewModel.openRecipePrep(recipe)
                                navController.navigate(AppRoutes.recipeDetail(recipe.id))
                            },
                            onOpenAllRecipes = navigateToRecipes,
                            onOpenSkill = { skill ->
                                navController.navigate(AppRoutes.skillDetail(skill.id))
                            },
                            onToggleTool = viewModel::toggleToolOwned
                        )
                    }

                    composable(AppRoutes.RECIPES) {
                        RecipesScreen(
                            progress = progress,
                            selectedLevel = selectedLevel,
                            selectedMealType = selectedMealType,
                            searchQuery = searchQuery,
                            onSelectLevel = viewModel::setLevelFilter,
                            onSelectMealType = viewModel::setMealTypeFilter,
                            onSearchChange = viewModel::setSearchQuery,
                            onOpenLanguagePicker = { showLanguageSheet = true },
                            onToggleFavorite = viewModel::toggleFavorite,
                            onOpenRecipe = { recipe ->
                                viewModel.openRecipePrep(recipe)
                                navController.navigate(AppRoutes.recipeDetail(recipe.id))
                            }
                        )
                    }

                    composable(AppRoutes.SKILLS) {
                        SkillsScreen(
                            progress = progress,
                            onOpenSkill = { skill ->
                                navController.navigate(AppRoutes.skillDetail(skill.id))
                            }
                        )
                    }

                    composable(AppRoutes.HELPER) {
                        HelperScreen(
                            onStartQuickTimer = { id, label, secs ->
                                viewModel.startOrToggleTimer(id, label, secs)
                            }
                        )
                    }

                    composable(
                        route = AppRoutes.RECIPE_DETAIL,
                        arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
                    ) { entry ->
                        val recipeId = entry.arguments?.getString("recipeId")
                        val recipe = CookingCatalog.recipes.find { it.id == recipeId }
                            ?: CookingCatalog.recipes.first()
                        RecipeDetailScreen(
                            recipe = recipe,
                            session = cookSession,
                            isFavorite = recipe.id in progress.favoriteRecipeIds,
                            isCompleted = recipe.id in progress.completedRecipeIds,
                            language = progress.selectedLanguage,
                            onBack = { navController.popBackStack() },
                            onToggleFavorite = { viewModel.toggleFavorite(recipe.id) },
                            onUpdateServings = viewModel::updateServings,
                            onToggleIngredient = viewModel::toggleIngredientChecked,
                            onToggleEquipment = viewModel::toggleEquipmentChecked,
                            onStartGuidedCooking = {
                                viewModel.startGuidedCooking(recipe)
                                navController.navigate(AppRoutes.cookMode(recipe.id))
                            }
                        )
                    }

                    composable(
                        route = AppRoutes.COOK_MODE,
                        arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
                    ) { entry ->
                        val recipeId = entry.arguments?.getString("recipeId")
                        val recipe = CookingCatalog.recipes.find { it.id == recipeId }
                            ?: CookingCatalog.recipes.first()
                        CookModeScreen(
                            recipe = recipe,
                            session = cookSession,
                            activeTimers = activeTimers,
                            voiceState = voiceState,
                            voiceUiEvents = viewModel.voiceUiEvents,
                            onBack = { navController.popBackStack() },
                            onStepChange = { idx -> viewModel.goToStep(idx, recipe.steps.size) },
                            onStartOrToggleTimer = viewModel::startOrToggleTimer,
                            onResetTimer = viewModel::resetTimer,
                            onFinishDish = { viewModel.completeCooking(recipe.id) },
                            onDismissCelebration = viewModel::dismissCelebration,
                            onReadStepAloud = { idx -> viewModel.readStepAloud(recipe, idx) },
                            onStopVoice = viewModel::stopVoiceSession,
                            onToggleAutoRead = viewModel::toggleAutoRead,
                            onToggleListening = viewModel::toggleHandsFreeListening,
                            onMicPermissionDenied = viewModel::reportMicPermissionDenied,
                            onOpenLanguagePicker = { showLanguageSheet = true }
                        )
                    }

                    composable(
                        route = AppRoutes.SKILL_DETAIL,
                        arguments = listOf(navArgument("skillId") { type = NavType.StringType })
                    ) { entry ->
                        val skillId = entry.arguments?.getString("skillId")
                        val skill = CookingCatalog.skillLessons.find { it.id == skillId }
                            ?: CookingCatalog.skillLessons.first()
                        SkillDetailScreen(
                            skill = skill,
                            isMastered = skill.id in progress.masteredSkillIds,
                            isSpeaking = voiceState.isSpeaking,
                            onBack = { navController.popBackStack() },
                            onToggleMastered = { viewModel.toggleSkillMastered(skill.id) },
                            onToggleSpeakSkill = {
                                if (voiceState.isSpeaking) {
                                    viewModel.stopVoiceSession()
                                } else {
                                    val script = buildString {
                                        append("${skill.title}. ")
                                        append("Golden rule: ${skill.keyTakeaway} ")
                                        skill.steps.forEach { s ->
                                            append("${s.title}. ${s.detail} ")
                                        }
                                        append("Chef tip: ${skill.proTip}")
                                    }
                                    viewModel.speakText(script)
                                }
                            },
                            onStopSpeaking = viewModel::stopVoiceSession
                        )
                    }
                }
            }
        }

        if (showLanguageSheet) {
            LanguagePickerSheet(
                selectedLanguage = progress.selectedLanguage,
                onSelectLanguage = viewModel::setAppLanguage,
                onDismiss = { showLanguageSheet = false }
            )
        }
    }
}
