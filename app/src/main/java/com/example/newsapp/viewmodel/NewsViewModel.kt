package com.example.newsapp.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.model.Article
import com.example.newsapp.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()

    private val _articles = mutableStateOf<List<Article>>(emptyList())
    val articles: State<List<Article>> = _articles

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    private val _selectedArticle = mutableStateOf<Article?>(null)
    val selectedArticle: State<Article?> = _selectedArticle

    fun selectArticle(article: Article) {
        _selectedArticle.value = article
    }

    init {
        fetchNews()
    }

    fun fetchNews() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                _articles.value = repository.getTopHeadlines()
            } catch (e: Exception) {
                Log.e("NewsViewModel", "Error fetching news", e)
                _errorMessage.value = "Failed to load news: ${e.message}\nPlease try again."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun searchNews(query: String) {
        if (query.isEmpty()) {
            fetchNews()
            return
        }
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                _articles.value = repository.searchNews(query)
            } catch (e: Exception) {
                Log.e("NewsViewModel", "Error searching news", e)
                _errorMessage.value = "Search failed: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
