package com.example.clase_15_11_25.data.model

data class Comments(
    val postId: Int,      // ID del post al que pertenece el comentario
    val id: Int,          // ID del comentario
    val name: String,     // Nombre del autor del comentario
    val correo: String,   // Correo del autor
    val body: String      // Contenido del comentario
)
