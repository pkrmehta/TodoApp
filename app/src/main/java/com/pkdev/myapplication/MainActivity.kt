package com.pkdev.myapplication

import android.content.Intent
import android.os.Bundle
import android.os.Parcelable
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.pkdev.myapplication.model.Todo
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.util.ArrayList
import kotlin.coroutines.coroutineContext

class MainActivity : AppCompatActivity() {

    lateinit var viewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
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

        val editText = findViewById<EditText>(R.id.editTitle)
        val descriptionEditText = findViewById<EditText>(R.id.editDescription)
        val addButton = findViewById<MaterialButton>(R.id.btnAdd)
        val showListBtn = findViewById<MaterialButton>(R.id.btnShowList)

        addButton.setOnClickListener {
            val title = editText.text.toString()
            val description = descriptionEditText.text.toString()
            if(title.isEmpty() || description.isEmpty()){
                Toast.makeText(this, "Please enter both title and description", Toast.LENGTH_SHORT).show()
            }
            else{
                val todo = Todo(title = title, description = description)
                viewModel.insertData(todo)

                editText.text.clear()
                descriptionEditText.text.clear()

               startActivity(Intent(this, ItemDetailsActivity::class.java))
            }

        }

        showListBtn.setOnClickListener {
            startActivity(Intent(this, ItemDetailsActivity::class.java))
        }


    }
}

