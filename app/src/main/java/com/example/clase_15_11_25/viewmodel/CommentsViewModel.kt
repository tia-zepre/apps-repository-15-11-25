package com.example.clase_15_11_25.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clase_15_11_25.data.model.Comments
import com.example.clase_15_11_25.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CommentsViewModel : ViewModel() {

    private val _comments = MutableStateFlow<List<Comments>>(emptyList())
    val comments: StateFlow<List<Comments>> = _comments

    fun loadComments() {
        viewModelScope.launch {
            try {
                _comments.value = RetrofitInstance.api.getAllComments()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
