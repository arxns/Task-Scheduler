package com.example.tasksheulder.Components.TaskApplication

import android.app.Application
import com.example.tasksheulder.Components.RoomBaseData.TasKDataBase

class TaskApplication: Application() {
    val database by lazy { TasKDataBase.getInstance(this) }
}