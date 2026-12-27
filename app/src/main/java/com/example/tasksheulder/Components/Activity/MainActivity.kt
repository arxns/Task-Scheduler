package com.example.tasksheulder.Components.Activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.tasksheulder.Components.Bar.AppBottomBar
import com.example.tasksheulder.Components.Bar.AppTopBar
import com.example.tasksheulder.Components.FAB.FAB
import com.example.tasksheulder.Components.Menu.DropDownMenuButton
import com.example.tasksheulder.Components.Navigation.AppNavigation
import com.example.tasksheulder.Components.RoomBaseData.TasKDataBase
import com.example.tasksheulder.Components.ui.theme.TaskSheulderTheme
import com.example.tasksheulder.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskSheulderTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun Main(
    navController: NavHostController
) {
    val scope = rememberCoroutineScope()
    var showMenu by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            AppTopBar(
                scope = scope
            )
        },
        bottomBar = {
            AppBottomBar(navController)
        },
        floatingActionButton = {
            DropDownMenuButton(
                onClick = {showMenu = true},
                onClick1 = {},
                onClick2 = {},
                onClick3 = {},
                icon = R.drawable.pencil,
                text1 = "Добавить мероприятие",
                text2 = "Добавить задачу",
                text3 = "Добавить свой вариант"
            )
        }
    )
    { innerPadding ->
        Column (
            modifier = Modifier.padding(innerPadding),
        ) {
        }

    }
}
@Preview
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Main(navController)
}