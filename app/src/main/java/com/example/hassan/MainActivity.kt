package com.example.hassan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.hassan.data.*
import com.example.hassan.mvi.*
import com.example.hassan.ui.TaskScreen
import com.example.hassan.ui.theme.HASSANTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = TaskDatabase.getDatabase(this)
        val repo = TaskRepository(db.taskDao())
        val vm = TaskViewModel(repo)

        setContent {
            HASSANTheme {
                TaskScreen(vm)
            }
        }
    }
}
