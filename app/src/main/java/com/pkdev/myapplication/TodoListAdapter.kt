package com.pkdev.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pkdev.myapplication.model.Todo

class TodoListAdapter(private val listener: deleteClickListener) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    val list = mutableListOf<Todo>()

    fun updateList(list: MutableList<Todo>){
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val title = itemView.findViewById<TextView>(R.id.txtTitle)
        val description = itemView.findViewById<TextView>(R.id.txtDesc)
        val deleteBtn = itemView.findViewById<ImageButton>(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        if(list == null){

        }
        else {
            val todo = list[position]
            if (holder is TodoViewHolder) {
                holder.title.text = todo.title
                holder.description.text = todo.description
                holder.deleteBtn.setOnClickListener {
                    listener.deleteItem(todo)
                }
            }
        }

    }

    override fun getItemCount(): Int {
        return list?.size ?: 0
    }

}