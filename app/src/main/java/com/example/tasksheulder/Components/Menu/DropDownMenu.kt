package com.example.tasksheulder.Components.Menu

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.tasksheulder.Components.FAB.FAB

@Composable
fun DropDownMenuButton(
    onClick: () -> Unit,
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
        FAB(onClick, icon)
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {expanded = false}
        ) {
            DropdownMenuItem(
                text = {text1},
                onClick = {onClick1}
            )
            DropdownMenuItem(
                text = {text2},
                onClick = {onClick2}
            )
            DropdownMenuItem(
                text = {text3},
                onClick = {onClick3}
            )
        }
    }
}