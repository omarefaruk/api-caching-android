package com.example.apicachingapplication.feature_reading.presentation.quran_surah_list.components

import android.R.attr.contentDescription
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudQueue
import androidx.compose.material.icons.filled.Download

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apicachingapplication.core.TextSizeOption
import com.example.apicachingapplication.feature_reading.domain.model.Surah

@Composable
fun SurahListItem(
    surah: Surah,
    textSize: TextSizeOption,
    onItemClick: (Surah) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 65.dp,
                end = 65.dp
        ),
        border = BorderStroke(
            width = 1.dp,
            color = Color(0xFFF5EBDD)
        ),
        colors = CardDefaults.outlinedCardColors(
            containerColor = Color.Transparent
        )

    ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(surah) }
                    .padding(
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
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
                    color = Color(0xFFD4AF37),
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
                    color = Color(0xFFF5EBDD),
                    style = MaterialTheme.typography.bodyMedium,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(
                    modifier = Modifier
                        .height(60.dp)
                )



            }


        }

    Spacer(
        modifier = Modifier
            .height(40.dp)
    )

    }




