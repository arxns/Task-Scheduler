package com.example.tasksheulder.Components.ViewModel

import android.app.Application
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import com.example.tasksheulder.Components.RoomBaseData.TasKDataBase
import com.example.tasksheulder.Components.TaskApplication.TaskApplication
import com.example.tasksheulder.Data.TaskExample
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel: ViewModel() {
    private val _taskItems = MutableStateFlow<Map<String, TaskExample>>(emptyMap())
    val taskItems: StateFlow<Map<String, TaskExample>> = _taskItems.asStateFlow()

    val db = 
}