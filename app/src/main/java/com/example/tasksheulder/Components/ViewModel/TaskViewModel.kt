package com.example.tasksheulder.Components.ViewModel

import androidx.lifecycle.ViewModel
import com.example.tasksheulder.Data.TaskExample
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskViewModel: ViewModel() {
    private val _taskItems = MutableStateFlow<Map<String, TaskExample>>(emptyMap())
    val taskItems: StateFlow<Map<String, TaskExample>> = _taskItems.asStateFlow()
}