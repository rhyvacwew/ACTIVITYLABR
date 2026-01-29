package com.example.hassan.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hassan.data.TaskEntity
import com.example.hassan.data.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TaskViewModel(private val repo: TaskRepository) : ViewModel() {

    private val _state = MutableStateFlow(TaskState())
    val state: StateFlow<TaskState> = _state

    init {
        viewModelScope.launch {
            repo.tasks.collect { list ->
                _state.value = TaskState(list)
            }
        }
    }

    fun processIntent(intent: TaskIntent) {
        when (intent) {
            is TaskIntent.AddTask -> addTask(intent.title, intent.description)
            is TaskIntent.ToggleTask -> toggle(intent.task)
            is TaskIntent.DeleteTask -> delete(intent.task)
        }
    }

    private fun addTask(title: String, desc: String) {
        viewModelScope.launch {
            repo.addTask(TaskEntity(title = title, description = desc))
        }
    }

    private fun toggle(task: TaskEntity) {
        viewModelScope.launch {
            repo.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }

    private fun delete(task: TaskEntity) {
        viewModelScope.launch {
            repo.deleteTask(task)
        }
    }
}
