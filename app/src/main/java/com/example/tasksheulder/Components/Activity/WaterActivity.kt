package com.example.tasksheulder.Components.Activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.tasksheulder.Components.Bar.AppBottomBar
import com.example.tasksheulder.Components.Bar.AppTopBar
import com.example.tasksheulder.Components.FAB.FAB
import com.example.tasksheulder.Components.Menu.DropDownMenuButton
import com.example.tasksheulder.Components.Navigation.AppNavigation
import com.example.tasksheulder.R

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
    navController: NavHostController
) {
    val scope = rememberCoroutineScope()
    Scaffold(
        topBar = {
            AppTopBar(scope)
        },
        bottomBar = {
            AppBottomBar(navController)
        },
        floatingActionButton = {
            DropDownMenuButton(
                onClick1 = {},
                onClick2 = {},
                onClick3 = {},
                icon = R.drawable.waterglass,
                text1 = "Добавить 200 мл",
                text2 = "Добавить 300 мл",
                text3 = "Добавить свой вариант"
            )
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