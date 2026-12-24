package com.toonnews.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.toonnews.app.ui.ToonNewsViewModel
import com.toonnews.app.ui.screens.ToonFeedScreen
import com.toonnews.app.ui.theme.ToonTheme

class MainActivity : ComponentActivity() {
    private val viewModel: ToonNewsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ToonTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ToonFeedScreen(viewModel = viewModel)
                }
            }
        }
    }
}
