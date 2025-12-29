package com.example.android2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.android2.data.local.GifEntity
import com.example.android2.data.repository.GiphyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class GifViewModel @Inject constructor(
    repository: GiphyRepository
) : ViewModel() {

    val gifs: Flow<PagingData<GifEntity>> = repository.getGifStream()
        .cachedIn(viewModelScope)
}