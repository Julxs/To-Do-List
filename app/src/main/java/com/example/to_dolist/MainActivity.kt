package com.example.to_dolist

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.to_dolist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val tasks = MyApplication.getTasks()

        adapter = TaskAdapter(
            tasks,
            onDelete = { task ->
                val current = MyApplication.getTasks()
                current.removeAll { it.id == task.id }
                MyApplication.saveTasks(current)
                adapter.updateTasks(current)
            },
            onComplete = { task ->
                val current = MyApplication.getTasks()
                val index = current.indexOfFirst { it.id == task.id }
                if (index != -1) current[index] = task
                MyApplication.saveTasks(current)
                adapter.updateTasks(current)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.fabAdd.setOnClickListener {
            showAddTaskDialog()
        }
    }

    private fun showAddTaskDialog() {
        val input = android.widget.EditText(this)
        input.hint = "Escribe una tarea..."

        AlertDialog.Builder(this)
            .setTitle("Nueva tarea")
            .setView(input)
            .setPositiveButton("Agregar") { _, _ ->
                val title = input.text.toString().trim()
                if (title.isNotEmpty()) {
                    val current = MyApplication.getTasks()
                    current.add(Task(title = title))
                    MyApplication.saveTasks(current)
                    adapter.updateTasks(current)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}