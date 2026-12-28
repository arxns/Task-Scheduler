package com.example.tasksheulder.Components.Menu

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.tasksheulder.Components.FAB.FAB

@Composable
fun DropDownMenuButton(
    onClick1: () -> Unit,
    onClick2: () -> Unit,
    onClick3: () -> Unit,
    @DrawableRes icon: Int,
    text1: String,
    text2: String,
    text3: String
) {
    var expanded by remember { mutableStateOf(false) }
    Box(
    ) {
        FAB(
            { expanded = true},
            icon
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {expanded = false}
        ) {
            DropdownMenuItem(
                text = {Text(text = text1, color = Color.Black)},
                onClick = {
                    onClick1
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = {Text(text = text2, color = Color.Black)},
                onClick = {
                    onClick2
                    expanded = false
                }
            )
            DropdownMenuItem(
                text = {Text(text = text3, color = Color.Black)},
                onClick = {
                    onClick3
                    expanded = false
                }
            )
        }
    }
}