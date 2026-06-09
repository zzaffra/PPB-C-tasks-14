package com.example.newsapp.repository

import com.example.newsapp.data.model.Article
import com.example.newsapp.network.API_KEY
import com.example.newsapp.network.RetrofitInstance

class NewsRepository {
    suspend fun getTopHeadlines(): List<Article> {
        return RetrofitInstance.api.getTopHeadlines(apiKey = API_KEY).articles
    }

    suspend fun searchNews(query: String): List<Article> {
        return RetrofitInstance.api.searchNews(query = query, apiKey = API_KEY).articles
    }
}
