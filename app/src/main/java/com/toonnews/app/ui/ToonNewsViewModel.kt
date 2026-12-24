package com.toonnews.app.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.toonnews.app.data.FallbackToonRepository
import com.toonnews.app.data.ToonItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URL

class ToonNewsViewModel(application: Application) : AndroidViewModel(application) {
    var feedList by mutableStateOf<List<ToonItem>>(emptyList())
        private set

    var selectedCategory by mutableStateOf("All")
        private set

    var currentTone by mutableStateOf("roast") // roast, deadpan, eli5
        private set

    var feedMode by mutableStateOf("stack") // stack, masonry
        private set

    var isRefreshing by mutableStateOf(false)
        private set

    // Live agent backend feed URL
    private val liveFeedUrl = "https://toonnews.pages.dev/feed.json"
    private val cacheFile = File(application.filesDir, "cached_feed.json")

    init {
        loadInitialFeed()
    }

    private fun loadInitialFeed() {
        // 1. Instantly load local cache if available so offline mode shows latest agent news
        val cached = loadFromCache()
        if (cached.isNotEmpty()) {
            feedList = cached
        } else {
            feedList = FallbackToonRepository.fallbackToons
        }

        // 2. Fetch live network feed in background
        loadFeed()
    }

    fun loadFeed() {
        viewModelScope.launch {
            isRefreshing = true
            val remoteToons = fetchLiveFeed(liveFeedUrl)
            if (remoteToons.isNotEmpty()) {
                feedList = remoteToons
                saveToCache(remoteToons)
            } else if (feedList.isEmpty()) {
                feedList = FallbackToonRepository.fallbackToons
            }
            isRefreshing = false
        }
    }

    private suspend fun fetchLiveFeed(urlStr: String): List<ToonItem> {
        return withContext(Dispatchers.IO) {
            try {
                val jsonString = URL(urlStr).readText()
                val type = object : TypeToken<List<ToonItem>>() {}.type
                val items: List<ToonItem> = Gson().fromJson(jsonString, type)
                items.filter { it.toneSafety != "skip" }
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    private fun saveToCache(items: List<ToonItem>) {
        try {
            val json = Gson().toJson(items)
            cacheFile.writeText(json)
        } catch (_: Exception) {
        }
    }

    private fun loadFromCache(): List<ToonItem> {
        return try {
            if (cacheFile.exists()) {
                val json = cacheFile.readText()
                val type = object : TypeToken<List<ToonItem>>() {}.type
                Gson().fromJson<List<ToonItem>>(json, type)?.filter { it.toneSafety != "skip" } ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun refreshFeed() {
        loadFeed()
    }

    fun selectCategory(category: String) {
        selectedCategory = category
    }

    fun setTone(tone: String) {
        currentTone = tone.lowercase()
    }

    fun toggleFeedMode(mode: String) {
        feedMode = mode
    }

    fun toggleFlip(itemId: String) {
        feedList = feedList.map { item ->
            if (item.id == itemId) {
                item.copy(isFlipped = !item.isFlipped)
            } else {
                item.copy(isFlipped = false)
            }
        }
    }

    fun toggleBookmark(itemId: String) {
        feedList = feedList.map { item ->
            if (item.id == itemId) {
                item.copy(isBookmarked = !item.isBookmarked)
            } else {
                item.copy()
            }
        }
    }

    fun react(itemId: String, emoji: String) {
        feedList = feedList.map { item ->
            if (item.id == itemId) {
                val newReactions = HashMap(item.reactions)
                val newActive = HashMap(item.activeReaction)
                val isActive = newActive[emoji] ?: false
                val currentCount = newReactions[emoji] ?: 0

                if (isActive) {
                    newReactions[emoji] = maxOf(0, currentCount - 1)
                    newActive[emoji] = false
                } else {
                    newReactions[emoji] = currentCount + 1
                    newActive[emoji] = true
                }
                item.copy(reactions = newReactions, activeReaction = newActive)
            } else {
                item.copy()
            }
        }
    }

    fun prefetchMoreIfNeeded(currentIndex: Int) {
        if (currentIndex >= feedList.size - 2) {
            // Silently append duplicated batch for endless bottomless feed
            val source = if (feedList.isNotEmpty()) feedList else FallbackToonRepository.fallbackToons
            val duplicated = source.shuffled().map {
                it.copy(id = "${it.id}-${System.currentTimeMillis()}")
            }
            feedList = feedList + duplicated
        }
    }
}
