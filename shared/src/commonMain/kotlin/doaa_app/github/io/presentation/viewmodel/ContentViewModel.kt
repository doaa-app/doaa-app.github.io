package doaa_app.github.io.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import doaa_app.github.io.data.model.ContentFile
import doaa_app.github.io.data.repository.ContentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * مدیریت دریافت و نگهداری دسته‌های محتوایی برنامه.
 */
class ContentViewModel(
    private val repository: ContentRepository
) : ViewModel() {

    private val _contents = MutableStateFlow<List<ContentFile>>(emptyList())
    val contents: StateFlow<List<ContentFile>> = _contents.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    /**
     * بارگذاری تمام دسته‌های محتوایی برنامه.
     */
    fun loadContents() {
        if (_isLoading.value || _contents.value.isNotEmpty()) return

        viewModelScope.launch {
            _isLoading.value = true

            try {
                _contents.value = repository.getAll()
            } finally {
                _isLoading.value = false
            }
        }
    }
}