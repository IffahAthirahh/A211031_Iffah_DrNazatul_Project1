package com.example.a211031_iffah_drnazatul_project1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a211031_iffah_drnazatul_project1.data.AquaUiState

@Composable
fun SummaryScreen(
    aquaUiState: AquaUiState,
    onResetClicked: () -> Unit,
    onContinueClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = aquaUiState.totalDrank.toFloat() / aquaUiState.dailyGoal

    // Detailed dynamic message
    val summaryMessage = when {
        aquaUiState.totalDrank == 0 -> "You didn't drink any water today. Let's do better tomorrow!"
        progress < 0.5f -> "A small start! Aim for at least half the goal next time."
        progress < 1.0f -> "So close! You were almost there. Just a few more sips!"
        progress == 1.0f -> "Perfect! You hit your goal exactly!"
        else -> "Legendary! You exceeded your goal! Hydration master!"
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (progress >= 1f) "Mission Accomplished!" else "Daily Progress",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = summaryMessage,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Total: ${aquaUiState.totalDrank} ml", style = MaterialTheme.typography.headlineLarge)
        Text("Goal: ${aquaUiState.dailyGoal} ml", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(32.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = onContinueClicked, modifier = Modifier.weight(1f)) {
                Text("Continue")
            }
            //trigger onresetclicked at ats line 148
            Button(onClick = onResetClicked, modifier = Modifier.weight(1f)) {
                Text("New Day")
            }
        }
    }
}