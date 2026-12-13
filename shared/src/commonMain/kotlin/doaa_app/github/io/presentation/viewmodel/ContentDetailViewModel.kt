package doaa_app.github.io.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import doaa_app.github.io.data.model.ContentItem
import doaa_app.github.io.data.repository.ContentRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * مدیریت دریافت و نگهداری جزئیات یک محتوای مشخص.
 */
class ContentDetailViewModel(
    private val repository: ContentRepository
) : ViewModel() {

    private val _content = MutableStateFlow<ContentItem?>(null)
    val content: StateFlow<ContentItem?> = _content.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private var loadingJob: Job? = null
    private var currentContentKey: String? = null

    /**
     * دریافت محتوای موردنظر و لغو بارگذاری قبلی در صورت نیاز.
     */
    fun loadContent(type: String, id: String) {
        val contentKey = "$type:$id"

        if (currentContentKey == contentKey) return

        currentContentKey = contentKey
        loadingJob?.cancel()

        _content.value = null
        _isLoading.value = true

        loadingJob = viewModelScope.launch {
            try {
                _content.value = repository.getItemById(type, id)
            } catch (exception: CancellationException) {
                throw exception
            } finally {
                if (currentContentKey == contentKey) {
                    _isLoading.value = false
                }
            }
        }
    }
}