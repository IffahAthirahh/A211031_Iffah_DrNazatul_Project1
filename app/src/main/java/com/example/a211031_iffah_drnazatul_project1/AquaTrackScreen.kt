package com.example.a211031_iffah_drnazatul_project1

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a211031_iffah_drnazatul_project1.ui.AquaViewModel
import com.example.a211031_iffah_drnazatul_project1.ui.EditProfileScreen
import com.example.a211031_iffah_drnazatul_project1.ui.HistoryScreen
import com.example.a211031_iffah_drnazatul_project1.ui.ProfileScreen
import com.example.a211031_iffah_drnazatul_project1.ui.SetupScreen
import com.example.a211031_iffah_drnazatul_project1.ui.SummaryScreen
import com.example.a211031_iffah_drnazatul_project1.ui.TrackerScreen

enum class AquaScreen(val title: String) {
    Tracker("AquaTrack"),
    History("My Drink Logs"),
    Summary("Daily Summary"),
    Profile("User Profile"),
    EditProfile("Edit My Info")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AquaAppBar(
    currentScreen: AquaScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit, //function to handle "back" click
    modifier: Modifier = Modifier
) {

    TopAppBar(
        title = { Text(currentScreen.title) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            //show back button only if nav logic allows
            if (canNavigateBack) {

                //when click, it tells NavController to go back
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        }
    )
}

@Composable
fun AquaTrackApp(
    viewModel: AquaViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = AquaScreen.valueOf(
        backStackEntry?.destination?.route ?: AquaScreen.Tracker.name
    )

    val uiState by viewModel.uiState.collectAsState()

    val showBackButton = navController.previousBackStackEntry != null &&
            currentScreen != AquaScreen.Tracker &&
            currentScreen != AquaScreen.History &&
            currentScreen != AquaScreen.Profile

    Scaffold(
        topBar = {
            AquaAppBar(
                currentScreen = currentScreen,
                canNavigateBack = showBackButton,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = AquaScreen.Tracker.name, // Starts at Home now
            modifier = Modifier.padding(innerPadding)
        ) {
            // Dashboard
            composable(route = AquaScreen.Tracker.name) {
                TrackerScreen(
                    aquaUiState = uiState,
                    onAddWater = { viewModel.addWater(it) },
                    onFinishDayClicked = {
                        viewModel.finishDay() // Lock the screen!
                        navController.navigate(AquaScreen.Summary.name)
                    },
                    onNavigateToHistory = { navController.navigate(AquaScreen.History.name) },
                    onNavigateToProfile = { navController.navigate(AquaScreen.Profile.name) }
                )
            }

            // History
            composable(route = AquaScreen.History.name) {
                HistoryScreen(
                    aquaUiState = uiState,
                    onNavigateToHome = { navController.popBackStack(AquaScreen.Tracker.name, false) },
                    onNavigateToProfile = { navController.navigate(AquaScreen.Profile.name) }
                )
            }

            // Profile (Viewing data)
            composable(route = AquaScreen.Profile.name) {
                ProfileScreen(
                    aquaUiState = uiState,
                    onEditClicked = { navController.navigate(AquaScreen.EditProfile.name) },
                    onNavigateToHome = { navController.popBackStack(AquaScreen.Tracker.name, false) },
                    onNavigateToHistory = { navController.navigate(AquaScreen.History.name) }
                )
            }

            // Edit Profile (Changing data)
            composable(route = AquaScreen.EditProfile.name) {
                EditProfileScreen(
                    currentName = uiState.userName,
                    currentGoal = uiState.dailyGoal,

                    //onsave trigger setProfile function at viewmodel
                    onSave = { name, goal ->
                        viewModel.setProfile(name, goal)
                        navController.popBackStack()
                    }
                )
            }

            // Summary
            composable(route = AquaScreen.Summary.name) {
                SummaryScreen(
                    aquaUiState = uiState,
                    onResetClicked = {
                        //trigger viewmodel to run logic
                        viewModel.resetDay()
                        navController.popBackStack(AquaScreen.Tracker.name, false)
                    },
                    onContinueClicked = {
                        viewModel.resumeDay()
                        //take back to tracker screen
                        navController.popBackStack(AquaScreen.Tracker.name, inclusive = false)
                    }
                )
            }

        }
    }
}