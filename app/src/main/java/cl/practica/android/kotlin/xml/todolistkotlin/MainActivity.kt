package cl.practica.android.kotlin.xml.todolistkotlin

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import cl.practica.android.kotlin.xml.todolistkotlin.Task.Companion.adapter
import cl.practica.android.kotlin.xml.todolistkotlin.Task.Companion.tasks
import cl.practica.android.kotlin.xml.todolistkotlin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    //private val taskList : MutableList<Task> = Task.Companion.tasks

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.btnAgregar.setOnClickListener {
            addTask()
        }

        setupRecyclerView()

    }

    private fun setupRecyclerView() {
        adapter = TaskAdapter(tasks)
        binding.rvTareas.adapter = adapter
        binding.rvTareas.layoutManager = LinearLayoutManager(this)
    }

    private fun addTask() {
        val taskName = binding.etTarea.text.toString()
        val task = Task(taskName)
        tasks.add(task)
        adapter.notifyItemInserted(tasks.size - 1)
        binding.etTarea.text.clear()
    }
}