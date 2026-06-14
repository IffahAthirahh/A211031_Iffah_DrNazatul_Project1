package com.example.a211031_iffah_drnazatul_project1.data

data class DrinkRecord(
    val amount: Int,
    val time: String
)
data class DailyRecord(
    val date: String,
    val totalAmount: Int,
    val drinks: List<DrinkRecord>
)
data class AquaUiState(
    val userName: String = "User", // Default name
    val dailyGoal: Int = 2000,
    val totalDrank: Int = 0,
    val lastDrinkTime: String = "--:--",
    val drinkHistory: List<DrinkRecord> = emptyList(),
    val pastRecords: List<DailyRecord> = emptyList(),
    val isDayEnded: Boolean = false
)