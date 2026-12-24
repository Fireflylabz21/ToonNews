package com.toonnews.app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.toonnews.app.data.FallbackToonRepository
import com.toonnews.app.data.ToonItem

class ToonNewsViewModel : ViewModel() {
    var feedList by mutableStateOf<List<ToonItem>>(emptyList())
        private set

    var selectedCategory by mutableStateOf("All")
        private set

    var currentTone by mutableStateOf("roast") // roast, deadpan, eli5
        private set

    var feedMode by mutableStateOf("stack") // stack, masonry
        private set

    init {
        loadFeed()
    }

    private fun loadFeed() {
        // Load fallback initial deck or feed.json
        feedList = FallbackToonRepository.fallbackToons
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
            val duplicated = FallbackToonRepository.fallbackToons.shuffled().map {
                it.copy(id = "${it.id}-${System.currentTimeMillis()}")
            }
            feedList = feedList + duplicated
        }
    }
}
