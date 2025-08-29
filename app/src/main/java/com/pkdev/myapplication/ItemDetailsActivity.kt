package com.pkdev.myapplication

import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textview.MaterialTextView
import com.pkdev.myapplication.model.Todo

class ItemDetailsActivity() : AppCompatActivity() {

    lateinit var viewModel: TaskViewModel
    lateinit var adapter: TodoListAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_item_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        try{
            val taskRepository = TaskRepository(TaskDatabase(this))
            val taskViewModelFactory = TaskViewModelFactory(taskRepository)
            viewModel = ViewModelProvider(this, taskViewModelFactory)[TaskViewModel::class.java]
        }
        catch (e: Exception){
            Log.d("Exception", "onCreate: ${e.message}")
        }

        adapter = TodoListAdapter(listener)

        val recyclerView = findViewById<RecyclerView>(R.id.rvList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.getAllData().observe(this) { fetchAllData ->
            if (fetchAllData.toMutableList().isEmpty()) {
                findViewById<MaterialTextView>(R.id.emptyListView).visibility = android.view.View.VISIBLE
            } else {
                findViewById<MaterialTextView>(R.id.emptyListView).visibility = android.view.View.GONE
            }
            adapter.updateList(fetchAllData.toMutableList())
        }


        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    private val listener = object : deleteClickListener {
        override fun deleteItem(todo: Todo) {
            viewModel.deleteData(todo)
        }

    }

}


interface deleteClickListener{
    fun deleteItem(todo: Todo)
}

