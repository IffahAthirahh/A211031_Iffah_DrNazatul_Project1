package com.example.a211031_iffah_drnazatul_project1.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211031_iffah_drnazatul_project1.data.AquaUiState
import kotlin.math.min

@Composable
fun TrackerScreen(
    aquaUiState: AquaUiState,
    onAddWater: (Int) -> Unit,
    onFinishDayClicked: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    var waterInput by remember { mutableStateOf("") }
    var showInput by remember { mutableStateOf(false) }
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        // HEADER
        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    //take username from ui state after viewmodel update
                    text = "Hi, ${aquaUiState.userName}!",
                    style = MaterialTheme.typography.displayMedium,
                    color = colors.primary
                )
                Text("Stay hydrated daily", fontSize = 13.sp, color = colors.onSurfaceVariant)
            }
        }

        Spacer(Modifier.height(10.dp))

        // CARD 1 - CIRCULAR HYDRATION PROGRESS
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                ),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(colors.surfaceVariant)
        ) {
            Column(
                Modifier.padding(16.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Today's Hydration", style = MaterialTheme.typography.titleLarge, color = colors.primary)

                Spacer(Modifier.height(8.dp))

                //motivation text
                //calculate percentage
                val progress = min(aquaUiState.totalDrank.toFloat() / aquaUiState.dailyGoal, 1f)

                val motivationText = when {
                    progress <= 0f -> "Start your hydration journey!"
                    progress < 0.5f -> "Good start! Keep sipping."
                    progress < 0.9f -> "Almost there! Just a bit more."
                    progress >= 1f -> "Goal achieved! You're a hydration pro!"
                    else -> "Keep going!"
                }

                Text(motivationText, style = MaterialTheme.typography.bodyLarge, color = colors.secondary)

                Spacer(Modifier.height(16.dp))

                Box(contentAlignment = Alignment.Center) {
                    // Background circle (Gray)
                    CircularProgressIndicator(
                        progress = { 1f },
                        modifier = Modifier.size(160.dp),
                        color = colors.onSurfaceVariant.copy(alpha = 0.2f),
                        strokeWidth = 12.dp
                    )

                    // Actual progress circle (Blue/Primary)
                    CircularProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.size(160.dp),
                        color = colors.primary,
                        strokeWidth = 12.dp
                    )

                    // Text inside the circle
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "${aquaUiState.totalDrank / 1000.0}L",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = colors.onSurface
                        )
                        Text(
                            //daily goal from edit profile to onsave to viewmodel to uistate
                            "of ${aquaUiState.dailyGoal / 1000.0}L",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onSurfaceVariant
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    text = "Last drink: ${aquaUiState.lastDrinkTime}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurface,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        if (aquaUiState.isDayEnded) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colors.secondaryContainer.copy(alpha = 0.4f)
                ),
                border = androidx.compose.foundation.BorderStroke(1.dp, colors.secondary.copy(alpha = 0.2f))
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Icon to make it look official
                    Icon(
                        imageVector = Icons.Default.Person, // Or use Icons.Default.Lock if imported
                        contentDescription = null,
                        tint = colors.secondary,
                        modifier = Modifier
                            .size(48.dp)
                            .background(colors.secondary.copy(alpha = 0.1f), CircleShape)
                            .padding(12.dp)
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Day Officially Closed",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = colors.onSecondaryContainer
                    )

                    Text(
                        text = "Your hydration for today has been logged.",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSecondaryContainer.copy(alpha = 0.7f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )

                    Spacer(Modifier.height(20.dp))

                    Button(
                        onClick = onFinishDayClicked,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colors.secondary)
                    ) {
                        Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("View Detailed Summary")
                    }
                }
            }
        } else {
            // VIEW WHEN DAY IS ACTIVE
            Button(
                onClick = { showInput = !showInput },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(if (showInput) "Close" else "Add Water")
            }

            AnimatedVisibility(visible = showInput) {
                Column {
                    Spacer(Modifier.height(12.dp))
                    TextField(
                        value = waterInput,
                        onValueChange = { waterInput = it },
                        label = { Text("Enter water (ml)") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(10.dp))

                    Button(
                        onClick = {
                            val input = waterInput.toIntOrNull()
                            if (input != null && input > 0) {
                                onAddWater(input)
                                waterInput = ""
                                showInput = false
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium
                    ) { Text("Confirm") }
                }
            }

            Spacer(Modifier.height(14.dp))

            OutlinedButton(
                onClick = onFinishDayClicked,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Finish Day & See Summary")
            }
        }

        // Pushes the nav bar to the bottom
        Spacer(Modifier.weight(1f))
        Spacer(Modifier.height(16.dp))

        // NAVIGATION ROW
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(colors.surfaceVariant)
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            // Home (Active)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(Icons.Filled.Home, "Home", colorFilter = ColorFilter.tint(colors.primary))
                Text("Home", style = MaterialTheme.typography.labelSmall, color = colors.primary)
            }

            // History
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToHistory() }
            ) {
                Image(Icons.Filled.Star, "History", colorFilter = ColorFilter.tint(colors.onSurfaceVariant))
                Text("History", fontSize = 11.sp, color = colors.onSurfaceVariant)
            }

            // Profile
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToProfile() }
            ) {
                Image(Icons.Filled.Person, "Profile", colorFilter = ColorFilter.tint(colors.onSurfaceVariant))
                Text("Profile", fontSize = 11.sp, color = colors.onSurfaceVariant)
            }
        }
    }
}