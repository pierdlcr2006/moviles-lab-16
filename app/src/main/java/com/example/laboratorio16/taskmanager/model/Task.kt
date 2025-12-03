package com.example.laboratorio16.taskmanager.model

import com.google.firebase.firestore.PropertyName

data class Task(
    val id: String = "",
    val title: String = "",
    val priority: String = "Medium", // Low, Medium, High
    val deadline: Long = 0L,
    @PropertyName("isCompleted")
    val isCompleted: Boolean = false
)
