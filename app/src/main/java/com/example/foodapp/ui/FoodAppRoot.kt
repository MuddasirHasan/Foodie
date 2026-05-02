package com.example.foodapp.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.foodapp.navigation.FoodNavGraph

@Composable
fun FoodAppRoot() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        FoodNavGraph(modifier = Modifier.padding(innerPadding))
    }
}
