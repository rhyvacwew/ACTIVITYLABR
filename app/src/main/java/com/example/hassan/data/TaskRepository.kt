package com.example.hassan.data

class TaskRepository(
    private val dao: TaskDao
) {
    val tasks = dao.getAllTasks()

    suspend fun addTask(task: TaskEntity) =
        dao.insertTask(task)

    suspend fun updateTask(task: TaskEntity) =
        dao.updateTask(task)

    suspend fun deleteTask(task: TaskEntity) =
        dao.deleteTask(task)
}
