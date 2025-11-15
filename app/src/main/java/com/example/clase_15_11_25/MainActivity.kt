package com.example.clase_15_11_25

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clase_15_11_25.ui.screens.CommentsScreen
import com.example.clase_15_11_25.ui.screens.PostScreen
import com.example.clase_15_11_25.ui.theme.ApiRestTheme
import com.example.clase_15_11_25.viewmodel.CommentsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
// Permite que la app dibuje contenido debajo de las barras del sistema
        WindowCompat.setDecorFitsSystemWindows(window, false)
// Aquí inicia Jetpack Compose
        setContent {
            ApiRestTheme {
                val postViewModel: com.example.clase_15_11_25.viewmodel.PostViewModel = viewModel()
                val commentsViewModel: CommentsViewModel = viewModel()
                PostScreen(viewModel = postViewModel)
                CommentsScreen(viewModel = commentsViewModel)

            }
        }
    }
}