package com.pkdev.myapplication

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.pkdev.myapplication.db.DbDAO
import com.pkdev.myapplication.model.Todo

@Database(entities = [Todo::class], version = 1, exportSchema = false)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun DbDAO(): DbDAO
    companion object {
        @Volatile
        private var INSTANCE: TaskDatabase? = null
        private val Lock = Any()

        operator fun invoke(context: Context) = INSTANCE ?: synchronized(Lock) {
            INSTANCE ?: createDatabase(context).also {
                INSTANCE = it
            }
        }

        private fun createDatabase(context: Context) = Room.databaseBuilder(
            context.applicationContext,
            TaskDatabase::class.java,
            "task_database"
        ).build()
    }
}