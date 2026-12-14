package com.example.tasksheulder.Activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.tasksheulder.Bar.AppBottomBar
import com.example.tasksheulder.Bar.AppTopBar
import com.example.tasksheulder.ui.theme.TaskSheulderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskSheulderTheme {
                val navController = rememberNavController()
                Main(navController = navController)
            }
        }
    }
}

@Composable
fun Main(
    navController: NavHostController
) {
    val scope = rememberCoroutineScope()
    Scaffold(
        topBar = {
            AppTopBar(
                scope = scope
            )
        },
        bottomBar = {
            AppBottomBar()
        }
    )
    { innerPadding ->
        Column (
            modifier = Modifier.padding(innerPadding),
        ) { }

    }

}

@Preview
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Main(navController)
}