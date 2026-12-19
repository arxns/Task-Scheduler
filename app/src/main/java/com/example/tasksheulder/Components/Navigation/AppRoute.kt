package com.example.tasksheulder.Components.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tasksheulder.Components.Activity.Main
import kotlinx.serialization.Serializable

@Composable
fun AppNavigation() {
    val myNavController = rememberNavController()
    NavHost(
        myNavController,
        startDestination = MainRoute
    ) {
        composable<MainRoute> {
            Main(navController = myNavController)
        }
    }
}

@Serializable
object MainRoute
@Serializable
object WaterRoute
@Serializable
object SleepRoute