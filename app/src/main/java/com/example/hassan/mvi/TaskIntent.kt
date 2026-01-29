package com.example.hassan.mvi

import com.example.hassan.data.TaskEntity

sealed class TaskIntent {
    data class AddTask(val title: String, val description: String) : TaskIntent()
    data class ToggleTask(val task: TaskEntity) : TaskIntent()
    data class DeleteTask(val task: TaskEntity) : TaskIntent()
}
