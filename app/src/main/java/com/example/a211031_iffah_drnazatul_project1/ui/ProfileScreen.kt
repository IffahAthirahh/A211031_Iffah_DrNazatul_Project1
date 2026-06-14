package com.example.a211031_iffah_drnazatul_project1.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211031_iffah_drnazatul_project1.data.AquaUiState

@Composable
fun ProfileScreen(
    aquaUiState: AquaUiState,
    onEditClicked: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- HEADER ---
        Text(
            text = "My Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = colors.primary,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(Modifier.height(24.dp))

        Box(contentAlignment = Alignment.BottomEnd) {
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(colors.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = null,
                    modifier = Modifier.size(65.dp),
                    tint = colors.primary
                )
            }
            // Small "Level" Badge
            Surface(
                color = colors.primary,
                shape = CircleShape,
                modifier = Modifier.size(32.dp),
                shadowElevation = 4.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "Lvl 1",
                        color = colors.onPrimary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = aquaUiState.userName,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Hydration Enthusiast",
            color = colors.secondary,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(24.dp))

        // --- STATS CARDS ROW ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(colors.primaryContainer.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Daily Goal", style = MaterialTheme.typography.labelSmall, color = colors.primary)
                    Text("${aquaUiState.dailyGoal}ml", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                }
            }
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(colors.secondaryContainer.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Records", style = MaterialTheme.typography.labelSmall, color = colors.secondary)

                    //.size return the number of days stored in the pastRecords
                    Text("${aquaUiState.pastRecords.size} Days", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        // --- SETTINGS LIST SECTION ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(colors.surface),
            shape = RoundedCornerShape(20.dp)
        ) {
            val settingsOptions = listOf(
                "Notification Reminders" to Icons.Default.Settings,
                "Unit Settings (ml/oz)" to Icons.Default.Star,
                "Privacy Policy" to Icons.Default.Person
            )

            settingsOptions.forEachIndexed { index, (title, icon) ->
                ListItem(
                    headlineContent = { Text(title, style = MaterialTheme.typography.bodyMedium) },
                    leadingContent = { Icon(icon, null, modifier = Modifier.size(20.dp), tint = colors.secondary) },
                    trailingContent = { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.clickable { /* Visual demo only */ }
                )
                if (index < settingsOptions.size - 1) {
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = colors.outlineVariant)
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        // --- EDIT BUTTON ---
        Button(
            onClick = onEditClicked,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
        ) {
            Text("Edit My Profile", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.weight(1f))

        // --- NAVIGATION BAR (GLUED TO BOTTOM) ---
        Surface(
            tonalElevation = 8.dp,
            shadowElevation = 12.dp,
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .background(colors.surfaceVariant)
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Home Icon
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { onNavigateToHome() }
                ) {
                    Icon(Icons.Filled.Home, "Home", tint = colors.onSurfaceVariant)
                    Text("Home", fontSize = 11.sp, color = colors.onSurfaceVariant)
                }

                // History Icon
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { onNavigateToHistory() }
                ) {
                    Icon(Icons.Filled.Star, "History", tint = colors.onSurfaceVariant)
                    Text("History", fontSize = 11.sp, color = colors.onSurfaceVariant)
                }

                // Profile Icon (Active)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.Person, "Profile", tint = colors.primary)
                    Text("Profile", fontSize = 11.sp, color = colors.primary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}