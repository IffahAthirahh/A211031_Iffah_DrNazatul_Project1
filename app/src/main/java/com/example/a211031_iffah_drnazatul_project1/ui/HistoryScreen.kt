package com.example.a211031_iffah_drnazatul_project1.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211031_iffah_drnazatul_project1.data.AquaUiState

@Composable
fun HistoryScreen(
    aquaUiState: AquaUiState,
    onNavigateToHome: () -> Unit,
    onNavigateToProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp)
    ) {
        /*Text(
            text = "Your Hydration Log",
            style = MaterialTheme.typography.displayMedium,
            color = colors.primary
        )*/
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {

            //section today
            item {
                Text(
                    text = "Today",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            //conditional listing, if the list empty, show a message
            if (aquaUiState.drinkHistory.isEmpty()) {
                item {
                    Text("No water drank yet today!", color = colors.onSurfaceVariant, modifier = Modifier.padding(bottom = 16.dp))
                }
            } else {
                //loops through drinkHistory list updated by viewModel
                items(aquaUiState.drinkHistory) { drink ->
                    DrinkHistoryCard(amount = drink.amount, time = drink.time, colors = colors)
                }
            }

            // nested loops.
            aquaUiState.pastRecords.forEach { pastDay ->
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(text = pastDay.date, style = MaterialTheme.typography.titleMedium, color = colors.primary)
                        Text(text = "Total: ${pastDay.totalAmount} ml", style = MaterialTheme.typography.labelMedium, color = colors.onSurfaceVariant)
                    }
                }

                items(pastDay.drinks) { drink ->
                    DrinkHistoryCard(amount = drink.amount, time = drink.time, colors = colors)
                }
            }
        }

        // NAVIGATION ROW
        Row(
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(colors.surfaceVariant).padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            //home (trigger navigation when click)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToHome() }
            ) {
                Image(Icons.Filled.Home, "Home", colorFilter = ColorFilter.tint(colors.onSurfaceVariant))
                Text("Home", fontSize = 11.sp, color = colors.onSurfaceVariant)
            }
            //history screen active
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(Icons.Filled.Star, "History", colorFilter = ColorFilter.tint(colors.primary))
                Text("History", style = MaterialTheme.typography.labelSmall, color = colors.primary)
            }

            //profile (not active and cannot click yet)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onNavigateToProfile() } // Add this line!
            ) {
                Image(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Profile",
                    colorFilter = ColorFilter.tint(colors.onSurfaceVariant)
                )
                Text("Profile", fontSize = 11.sp, color = colors.onSurfaceVariant)
            }
        }
    }
}

// Extracted this into a mini-function to keep the code clean since we use it twice!
@Composable
fun DrinkHistoryCard(amount: Int, time: String, colors: ColorScheme) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(colors.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("+${amount} ml", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = colors.primary)
            Text(time, style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
        }
    }
}