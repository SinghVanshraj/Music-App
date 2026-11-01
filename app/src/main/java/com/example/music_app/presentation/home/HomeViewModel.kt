package com.example.music_app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.music_app.data.paging.SongPagingSource
import com.example.music_app.domain.model.Song
import com.example.music_app.domain.usecases.home.GetSongsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.cache
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
@HiltViewModel
class HomeViewModel @Inject constructor(
    getSongsUseCase: GetSongsUseCase,
    getLocalSongsUseCase: com.example.music_app.domain.usecases.local.GetSongsUseCase
) : ViewModel() {
    val songs: Flow<PagingData<Song>> = getSongsUseCase().cachedIn(viewModelScope)
    val recentSongs: StateFlow<List<Song>> = getLocalSongsUseCase().stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5_000), emptyList())
}