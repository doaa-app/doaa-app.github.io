package doaa_app.github.io.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import doaa_app.github.io.data.model.ContentItem
import doaa_app.github.io.data.repository.ContentRepository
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

    /**
     * دریافت محتوای موردنظر بر اساس نوع دسته و شناسه.
     */
    fun loadContent(type: String, id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _content.value = null

            try {
                _content.value = repository.getItemById(type, id)
            } finally {
                _isLoading.value = false
            }
        }
    }
}