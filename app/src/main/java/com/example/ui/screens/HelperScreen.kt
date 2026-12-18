package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CookingCatalog
import com.example.model.formatQuantity
import com.example.ui.theme.JetBrainsMonoFontFamily
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HelperScreen(
    onStartQuickTimer: (String, String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedStaple by remember { mutableStateOf(CookingCatalog.conversionStaples.first()) }
    var cupsAmount by remember { mutableDoubleStateOf(1.0) }
    var customTimerMinutes by remember { mutableIntStateOf(5) }
    var swapQuery by remember { mutableStateOf("") }

    val filteredSwaps = remember(swapQuery) {
        val q = swapQuery.trim().lowercase()
        if (q.isEmpty()) {
            CookingCatalog.substitutions
        } else {
            CookingCatalog.substitutions.filter {
                it.missingIngredient.lowercase().contains(q) ||
                    it.swapWith.lowercase().contains(q) ||
                    it.category.lowercase().contains(q)
            }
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
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Kitchen Helper",
                        style = MaterialTheme.typography.headlineLarge
                    )
                    Text(
                        text = "Instant timers, unit conversions & ingredient rescues",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 1. Quick Kitchen Timer
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Quick Kitchen Timer",
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(1, 3, 5, 8, 10, 15).forEach { mins ->
                                OutlinedButton(
                                    onClick = {
                                        onStartQuickTimer(
                                            "quick_${mins}m",
                                            "$mins-min Kitchen Timer",
                                            mins * 60
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Text("${mins}m")
                                }
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = { customTimerMinutes = (customTimerMinutes - 1).coerceAtLeast(1) }
                                ) {
                                    Icon(Icons.Filled.Remove, contentDescription = "Decrease minutes")
                                }
                                Text(
                                    text = "$customTimerMinutes min",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = JetBrainsMonoFontFamily
                                    )
                                )
                                IconButton(
                                    onClick = { customTimerMinutes = (customTimerMinutes + 1).coerceAtMost(90) }
                                ) {
                                    Icon(Icons.Filled.Add, contentDescription = "Increase minutes")
                                }
                            }
                            Button(
                                onClick = {
                                    onStartQuickTimer(
                                        "quick_custom",
                                        "$customTimerMinutes-min Timer",
                                        customTimerMinutes * 60
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("start_custom_timer_button")
                            ) {
                                Text("Start Timer")
                            }
                        }
                    }
                }
            }

            // 2. Unit & Cup-to-Gram Converter
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Measurement Converter",
                            style = MaterialTheme.typography.titleLarge
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(CookingCatalog.conversionStaples, key = { it.id }) { staple ->
                                FilterChip(
                                    selected = selectedStaple.id == staple.id,
                                    onClick = { selectedStaple = staple },
                                    label = { Text(staple.name) }
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            listOf(0.25, 0.33, 0.5, 0.75, 1.0, 2.0).forEach { cup ->
                                FilterChip(
                                    selected = cupsAmount == cup,
                                    onClick = { cupsAmount = cup },
                                    label = { Text("${formatQuantity(cup)} c") }
                                )
                            }
                        }

                        val ml = (cupsAmount * 240.0).roundToInt()
                        val tbsp = (cupsAmount * 16.0)
                        val tsp = (cupsAmount * 48.0)
                        val grams = (cupsAmount * selectedStaple.gramsPerCup).roundToInt()

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                ConversionStat(label = "Grams", value = "${grams}g")
                                ConversionStat(label = "Milliliters", value = "${ml}ml")
                                ConversionStat(label = "Tbsp", value = formatQuantity(tbsp))
                                ConversionStat(label = "Tsp", value = formatQuantity(tsp))
                            }
                        }
                    }
                }
            }

            // 3. Quick Ingredient Substitutions
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SwapHoriz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "Out of an Ingredient?",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                    OutlinedTextField(
                        value = swapQuery,
                        onValueChange = { swapQuery = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("swap_search_input"),
                        placeholder = { Text("Search butter, garlic, lemon, buttermilk...") },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        trailingIcon = {
                            if (swapQuery.isNotEmpty()) {
                                IconButton(onClick = { swapQuery = "" }) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Clear")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            }

            items(filteredSwaps, key = { it.id }) { sub ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Missing: ${sub.missingIngredient}",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = sub.ratio,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(
                            text = "Use instead: ${sub.swapWith}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Best for: ${sub.bestFor}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ConversionStat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(
                fontFamily = JetBrainsMonoFontFamily
            ),
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
