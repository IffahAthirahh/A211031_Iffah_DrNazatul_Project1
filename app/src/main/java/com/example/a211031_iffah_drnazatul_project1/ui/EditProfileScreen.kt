package com.example.a211031_iffah_drnazatul_project1.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EditProfileScreen(
    currentName: String,
    currentGoal: Int,
    onSave: (String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var nameInput by remember { mutableStateOf(currentName) }
    var goalSliderValue by remember { mutableFloatStateOf(currentGoal.toFloat()) }
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(24.dp)
    ) {
        Text("Update Profile", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Keep your details up to date", color = colors.onSurfaceVariant)

        Spacer(Modifier.height(32.dp))

        // input name
        OutlinedTextField(
            value = nameInput,
            onValueChange = { nameInput = it },
            label = { Text("How should we call you?") },
            leadingIcon = { Icon(Icons.Default.Person, null) },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(32.dp))

        // goal slider
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(colors.surfaceVariant.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(Modifier.padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Daily Water Goal", fontWeight = FontWeight.Bold)
                    Text("${goalSliderValue.toInt()} ml", color = colors.primary, fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.height(16.dp))

                Slider(
                    value = goalSliderValue,
                    //update ui when user change it (only see in screen)
                    onValueChange = { goalSliderValue = it },
                    valueRange = 1000f..4000f,
                    steps = 5 // Snaps to every 500ml roughly
                )

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("1L", style = MaterialTheme.typography.labelSmall)
                    Text("4L", style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        Spacer(Modifier.height(40.dp))

        Button(
            //onsave bring the name and goal at aquatrackscreen
            onClick = { onSave(nameInput, goalSliderValue.toInt()) },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = ButtonDefaults.buttonElevation(8.dp)
        ) {
            Text("Save Changes", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        //when click button it trigger onsave line 134 ats

        /*TextButton(
            onClick = { /* Handle cancel */ },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
            Text("Discard Changes", color = colors.error)
        }*/
    }
}