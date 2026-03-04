package cl.practica.android.kotlin.xml.todolistkotlin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.recyclerview.widget.RecyclerView


class TaskAdapter ( private val tasks: List<Task>): RecyclerView.Adapter<TaskAdapter.TaskViewHolder>(){
    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val taskNameTextView: TextView = itemView.findViewById(R.id.itemTask) // El id del item que representa cada tarea
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
            TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.task_item_list, parent, false) // El layout que contiene el item que representa cada tarea
        return TaskViewHolder(view)
    }
    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.taskNameTextView.text = task.name
    }
    override fun getItemCount(): Int {
        return tasks.size
    }
}
