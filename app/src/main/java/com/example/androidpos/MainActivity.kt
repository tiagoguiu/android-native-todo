package com.example.androidpos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.androidpos.todo.presentation.TodoScreen
import com.example.androidpos.todo.presentation.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val todoViewModel: TodoViewModel = viewModel(factory = TodoViewModel.Factory())
            MaterialTheme {
                Surface(modifier = Modifier) {
                    TodoScreen(viewModel = todoViewModel)
                }
            }
        }
    }
}