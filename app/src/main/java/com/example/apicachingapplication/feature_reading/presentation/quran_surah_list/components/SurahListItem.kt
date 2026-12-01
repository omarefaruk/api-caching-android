package com.example.apicachingapplication.feature_reading.presentation.quran_surah_list.components


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apicachingapplication.core.TextSizeOption
import com.example.apicachingapplication.core.ui.theme.DeepBrown
import com.example.apicachingapplication.core.ui.theme.DeepGold
import com.example.apicachingapplication.core.ui.theme.DividerSand
import com.example.apicachingapplication.feature_reading.domain.model.Surah


@Composable
fun SurahListItem(
    surah: Surah,
    textSize: TextSizeOption,
    onItemClick: (Surah) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(surah) }
            .padding(
            ),
        verticalAlignment = Alignment.CenterVertically
        //horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = if (surah.isCached) Icons.Default.CheckCircle else Icons.Default.Download,
                contentDescription = if (surah.isCached) "Cached" else "Not cached",
                tint = Color(0xFFF5EBDD)
            )

            Spacer(
                modifier = Modifier
                    .width(30.dp)
            )

            Text(
                text = "${surah.surahNumber}",
                fontSize = textSize.englishSp.sp,
                color = DeepGold,
                style = MaterialTheme.typography.bodyMedium,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(
                modifier = Modifier
                    .width(30.dp)
            )
            Text(
                text = "${surah.surahName}",
                fontSize = textSize.englishSp.sp,
                color = DeepBrown,
                style = MaterialTheme.typography.bodyMedium,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(
                modifier = Modifier
                    .height(60.dp)
            )
        }

    HorizontalDivider(color = DividerSand)
}





