package com.example.apicachingapplication.feature_reading.presentation.quran_surah_list

import android.R.attr.top
import androidx.compose.foundation.background
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.apicachingapplication.core.TextSizeOption
import com.example.apicachingapplication.feature_reading.presentation.Screen
import com.example.apicachingapplication.feature_reading.presentation.quran_surah_list.components.SurahListItem




enum class ListLayout { PHONE, TABLET_PORTRAIT, TABLET_LANDSCAPE }

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun SurahListScreen(
    navController: NavController,
    textSize: TextSizeOption,
    viewModel: SurahListViewModel = hiltViewModel(),
    registerAction: (() -> Unit) -> Unit,
    onCacheStatusChanged: (Boolean) -> Unit
) {

    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass

    LaunchedEffect(Unit) {
        viewModel.getSurahs()
        registerAction { viewModel.cacheAllSurahs() }
    }

    val state = viewModel.state.value

    LaunchedEffect(state.surahs) {
        onCacheStatusChanged(state.surahs.all {surah -> surah.isCached})
    }

    Box(
        modifier = Modifier.fillMaxSize()) {
        LazyColumn (
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 25.dp)
        )
        {
            items(state.surahs) { surah ->
                SurahListItem(
                    surah = surah,
                    textSize = textSize,
                    onItemClick = {
                        navController.navigate(Screen.SurahDetailScreen.route + "/${surah.surahNumber}")
                    }
                )
            }
        }

        if(state.error.isNotBlank()) {
            Text(
                text = state.error,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .align(Alignment.Center)
            )
        }
        if(state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
        if(state.isCacheAllLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}

