package com.example.clase_15_11_25.repository

import com.example.clase_15_11_25.data.model.Post
import com.example.clase_15_11_25.data.remote.RetrofitInstance
// Este repositorio se encarga de acceder a los datos usando Retrofit
class PostRepository {
    // Función que obtiene los posts desde la API
    suspend fun getPosts(): List<Post> {
        return RetrofitInstance.api.getPosts()
    }
}