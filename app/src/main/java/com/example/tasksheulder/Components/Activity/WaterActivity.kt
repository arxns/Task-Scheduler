package com.example.tasksheulder.Components.Activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tasksheulder.Components.Bar.AppBottomBar
import com.example.tasksheulder.Components.Bar.AppTopBar
import com.example.tasksheulder.Components.Navigation.AppNavigation

class WaterActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun Water(
    navController: NavController
) {
    val scope = rememberCoroutineScope()
    Scaffold(
        topBar = {
            AppTopBar(scope)
        },
        bottomBar = {
            AppBottomBar(navController)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {

        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun WaterScreen() {
    val myNavController = rememberNavController()
    Water(myNavController)
}