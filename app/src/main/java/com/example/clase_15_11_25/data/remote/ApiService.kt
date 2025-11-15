package com.example.clase_15_11_25.data.remote

import com.example.clase_15_11_25.data.model.Comments
import com.example.clase_15_11_25.data.model.Post
import retrofit2.http.GET
// Esta interfaz define los endpoints HTTP
interface ApiService {
    // Define una solicitud GET al endpoint /posts
    @GET(value = "/posts")
    suspend fun getPosts(): List<Post>

    // Si quieres todos los comentarios (opcional)
    @GET("/comments")
    suspend fun getAllComments(): List<Comments>
}