package com.example.apicachingapplication.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.res.imageResource
import com.example.apicachingapplication.R

@Composable
fun rememberPatternBrush(): ShaderBrush {
    val image = ImageBitmap.imageResource(R.drawable.header_pattern)
    return remember(image) {
        ShaderBrush(ImageShader(image, TileMode.Mirror, TileMode.Mirror))
    }
}