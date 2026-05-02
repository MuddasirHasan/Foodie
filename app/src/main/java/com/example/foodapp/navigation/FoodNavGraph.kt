package com.example.foodapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.foodapp.ui.home.HomeScreen
import com.example.foodapp.ui.next.NextScreen

@Composable
fun FoodNavGraph(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier,
    ) {
        composable(Routes.HOME) {
            HomeScreen(onNavigateNext = { navController.navigate(Routes.NEXT) })
        }
        composable(Routes.NEXT) {
            NextScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
