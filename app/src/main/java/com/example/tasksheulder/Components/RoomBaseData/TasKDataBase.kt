package com.example.tasksheulder.Components.RoomBaseData

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase

@Database(entities = [TaskEntity::class], version = 1)
abstract class TasKDataBase : RoomDatabase() {
    abstract fun taskDao(): TaskDAO

    companion object {
        @Volatile private var INSTANCE: TasKDataBase? = null

        fun getInstance(content: Context): TasKDataBase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    content.applicationContext,
                    TasKDataBase::class.java,
                    "task.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}