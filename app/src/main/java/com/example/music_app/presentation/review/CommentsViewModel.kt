package com.example.music_app.presentation.review

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_app.domain.model.song.Review
import com.example.music_app.domain.usecases.review.DeleteReviewUseCase
import com.example.music_app.domain.usecases.review.GetReviewsUseCase
import com.example.music_app.domain.usecases.review.SubmitReviewUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommentsViewModel @Inject constructor(
    private val getReviewsUseCase: GetReviewsUseCase,
    private val submitReviewUseCase: SubmitReviewUseCase,
    private val deleteReviewUseCase: DeleteReviewUseCase
): ViewModel() {
    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val review = _reviews.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _message = Channel<String>(Channel.BUFFERED)
    val message = _message.receiveAsFlow()

    private var loadingSongId: String? = null

    fun load(id: String) {
        android.util.Log.d("Reviews", "load called songId=$id")
        if(loadingSongId == id) _reviews.value = emptyList()
        loadingSongId = id
        viewModelScope.launch {
            _loading.value = true
            _reviews.value = getReviewsUseCase(id)
            _loading.value = false
        }
    }

    fun post(songId: String,rating: Int, text: String) {
        android.util.Log.d("Reviews", "post called songId=$songId rating=$rating")
        viewModelScope.launch {
            submitReviewUseCase(songId, rating, text)
                .onSuccess { _message.trySend("Review posted"); load(songId) }
                .onFailure { _message.trySend(it.message ?: "Couldn't post review") }
        }
    }

    fun remove(songId: String,review: Review) {
        viewModelScope.launch {
            deleteReviewUseCase(review.id)
                .onSuccess { load(songId) }
                .onFailure { _message.trySend(it.message ?: "Couldn't remove review") }
        }
    }
}