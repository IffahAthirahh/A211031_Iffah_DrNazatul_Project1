package com.example.a211031_iffah_drnazatul_project1.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun SetupScreen(
    onNextButtonClicked: (String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var nameInput by remember { mutableStateOf("") }
    var goalInput by remember { mutableStateOf("2000") }
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(24.dp), // Increased padding slightly for a breathing room
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 1. Added a welcoming visual element
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(colors.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Person,
                contentDescription = "Profile Setup",
                modifier = Modifier.size(40.dp),
                tint = colors.primary
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 2. Clearer, more engaging typography
        Text(
            text = "Welcome to AquaTrack!",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = colors.primary
        )
        Text(
            text = "Let's set up your hydration profile.",
            style = MaterialTheme.typography.bodyLarge,
            color = colors.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp, bottom = 32.dp)
        )

        // Name Input (captures user name)
        OutlinedTextField(
            value = nameInput,
            onValueChange = { nameInput = it },
            label = { Text("What should we call you?") },
            leadingIcon = { Icon(Icons.Filled.Person, contentDescription = "Name") }, // Added icon
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Goal Input (captures water target)
        OutlinedTextField(
            value = goalInput,
            onValueChange = { goalInput = it },
            label = { Text("Daily Goal (ml)") },
            supportingText = { Text("Health experts recommend around 2000ml - 3000ml daily.") }, // Pro touch!
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(40.dp))

        //button only enabled if the name is not empty
        Button(
            onClick = {
                val goal = goalInput.toIntOrNull() ?: 2000

                //sends setup data to app controller
                onNextButtonClicked(nameInput, goal)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp), // Slightly taller button feels better to tap

            //prevents proceeding with an empty name
            enabled = nameInput.isNotBlank(),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Start Tracking", style = MaterialTheme.typography.titleMedium)
        }
    }
}