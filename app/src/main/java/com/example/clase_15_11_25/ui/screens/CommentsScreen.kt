package com.example.clase_15_11_25.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clase_15_11_25.viewmodel.CommentsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentsScreen(
    viewModel: CommentsViewModel = viewModel()
) {

    val comments = viewModel.comments.collectAsState().value

    // Cargar comentarios al mostrar la pantalla
    LaunchedEffect(Unit) {
        viewModel.loadComments()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Listado de Comentarios") }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(comments) { comment ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {

                            Text(
                                text = "Nombre: ${comment.name}",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Correo: ${comment.correo}",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Divider(modifier = Modifier.padding(vertical = 8.dp))

                            Text(
                                text = comment.body,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }
        }
    }
}
