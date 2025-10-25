package com.jh.daily_journal.ui.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jh.daily_journal.ui.MainViewModel
import com.jh.daily_journal.ui.screens.HomeScreen

@Composable
fun NavGraph(viewModel: MainViewModel, start: String = "home") {
    val navController = rememberNavController()

    Log.d("NavGraph_DEBUG", "🗺️ NavGraph iniciado - Start: $start")

    NavHost(navController = navController, startDestination = start) {
        composable("home") {
            Log.d("NavGraph_DEBUG", "📍 Navegando a HomeScreen")
            HomeScreen(viewModel = viewModel)
        }
    }
}