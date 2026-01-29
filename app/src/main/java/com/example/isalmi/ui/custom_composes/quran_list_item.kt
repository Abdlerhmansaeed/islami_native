package com.example.isalmi.ui.custom_composes

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.isalmi.R
import com.example.isalmi.ui.data_classes.SuraData

@Composable
fun quranListItem(suraData: SuraData, onItemClick: (suraId: Int) -> Unit) {
    Row(
        Modifier
            .clickable {
                onItemClick(suraData.number)
            }
            .padding(16.dp)
            .fillMaxWidth()) {
        Box(contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(id = R.drawable.sura_number_item),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
            Text(
                "${suraData.number}",
                textAlign = TextAlign.Center,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text(
                suraData.englishName, color = Color.White,
                fontWeight = FontWeight.Bold

            )

            Spacer(Modifier.height(8.dp))
            Text(
                "${suraData.numberOfAyahs} Verses",
                color = Color.White,
                fontWeight = FontWeight.Bold

            )
        }
        Spacer(Modifier.weight(1f))
        Text(
            suraData.name, color = Color.White, fontWeight = FontWeight.Bold

        )
    }
}