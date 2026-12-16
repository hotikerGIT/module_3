package com.example.module_3.tasks3_6.task5

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavigationScreen() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Home"
    ) {

        composable("Home") {
            HomeScreen(
                onNavigateToDetails = {
                    navController.navigate("Details")
                }
            )
        }

        composable("Details") {
            DetailsScreen()
        }
    }
}

@Composable
fun HomeScreen(onNavigateToDetails: () -> Unit) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Главный экран")

        Button(
            onClick = {
                onNavigateToDetails()
            }
        ) {
            Text("Перейти к подробностям")
        }
    }
}

@Composable
fun DetailsScreen() {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Экран подробностей")

        Text("Это второй экран приложения.")
    }
}

@Preview(showBackground = true)
@Composable
fun NavigationScreenPreview() {
    NavigationScreen()
}