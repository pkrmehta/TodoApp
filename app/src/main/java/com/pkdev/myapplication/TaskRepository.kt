package com.pkdev.myapplication

import androidx.lifecycle.LiveData
import com.pkdev.myapplication.model.Todo

class TaskRepository(private val db: TaskDatabase) {



    fun insert(todo: Todo) {
        db.DbDAO().insert(todo)
    }

    fun delete(todo: Todo) {
        db.DbDAO().delete(todo)
    }

    fun getAllTodoList() = db.DbDAO().getAll()


}