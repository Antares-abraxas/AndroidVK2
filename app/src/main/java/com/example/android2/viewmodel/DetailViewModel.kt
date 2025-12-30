package com.example.android2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android2.data.local.GifEntity
import com.example.android2.data.repository.GiphyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: GiphyRepository
) : ViewModel() {

    private val _gif = MutableStateFlow<GifEntity?>(null)
    val gif: StateFlow<GifEntity?> = _gif

    fun loadGifById(id: String) {
        viewModelScope.launch {
            _gif.value = repository.getGifById(id)
        }
    }
}