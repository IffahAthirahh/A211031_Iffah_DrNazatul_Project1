package com.example.a211031_iffah_drnazatul_project1.ui

import androidx.lifecycle.ViewModel
import com.example.a211031_iffah_drnazatul_project1.data.AquaUiState
import com.example.a211031_iffah_drnazatul_project1.data.DailyRecord
import com.example.a211031_iffah_drnazatul_project1.data.DrinkRecord
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

//child class         //parent class
class AquaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AquaUiState())
    val uiState: StateFlow<AquaUiState> = _uiState.asStateFlow()

    fun setProfile(name: String, goal: Int) {
        //updated based on edit profile to onsave and to viewmodel
        //update at ui state
        _uiState.update { currentState ->
            currentState.copy(userName = name, dailyGoal = goal)
        }
    }

    //Logic and calculation for AddWater
    //After that updates at uiState
    fun addWater(amount: Int) {
        val currentTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
        val newRecord = DrinkRecord(amount = amount, time = currentTime)

        _uiState.update { currentState ->
            currentState.copy(
                //update total
                totalDrank = currentState.totalDrank + amount,
                //update last drink time
                lastDrinkTime = currentTime,
                //Update history list
                drinkHistory = listOf(newRecord) + currentState.drinkHistory
            )
        }
    }
    fun finishDay() {
        _uiState.update { it.copy(isDayEnded = true) }
    }

    fun resumeDay() {
        _uiState.update { it.copy(isDayEnded = false) }
    }

    fun resetDay() {
        val currentDate = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date())
        _uiState.update { currentState ->

            //add to existing list of past records
            val updatedPastRecords = if (currentState.totalDrank > 0) {
                //create past day record
                val finishedDay = DailyRecord(
                    date = currentDate,
                    totalAmount = currentState.totalDrank,
                    drinks = currentState.drinkHistory
                )
                //add to history list
                listOf(finishedDay) + currentState.pastRecords
            } else {
                currentState.pastRecords
            }

            //reset today value to 0
            currentState.copy(
                totalDrank = 0,
                lastDrinkTime = "--:--",
                drinkHistory = emptyList(),
                pastRecords = updatedPastRecords,
                isDayEnded = false // IMPORTANT: Unlock the screen for the new day
            )
        }
    }
}