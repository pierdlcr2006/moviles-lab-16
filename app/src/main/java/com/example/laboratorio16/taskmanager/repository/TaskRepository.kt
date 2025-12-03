package com.example.laboratorio16.taskmanager.repository

import com.example.laboratorio16.taskmanager.model.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class TaskRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private val tasksCollection
        get() = firestore.collection("users")
            .document(auth.currentUser?.uid ?: "anonymous")
            .collection("tasks")

    fun getTasks(): Flow<List<Task>> {
        return tasksCollection.snapshots().map { snapshot ->
            snapshot.toObjects(Task::class.java)
        }
    }

    suspend fun addTask(task: Task): Result<Unit> {
        return try {
            val id = tasksCollection.document().id
            tasksCollection.document(id).set(task.copy(id = id)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateTask(task: Task): Result<Unit> {
        return try {
            tasksCollection.document(task.id).set(task).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteTask(taskId: String): Result<Unit> {
        return try {
            tasksCollection.document(taskId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
