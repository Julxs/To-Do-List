package com.example.to_dolist

data class Task(
    val id: String = System.currentTimeMillis().toString(),
    val title: String,
    val isCompleted: Boolean = false
)