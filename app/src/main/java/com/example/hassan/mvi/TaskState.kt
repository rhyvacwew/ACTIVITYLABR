package com.example.hassan.mvi

import com.example.hassan.data.TaskEntity

data class TaskState(
    val tasks: List<TaskEntity> = emptyList()
)
