package com.example.isalmi.ui.custom_composes

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Preview
@Composable
fun LastOpenedSuraBox(modifier: Modifier) {
    Box(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = Color.White,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(16.dp),
    ) {
        Row(

        ) {
            Column {
                customBoxText(text = "Sura Name")

                customBoxText(text = "Number of Versies")

                customBoxText(text = "Last Opend")
//                Icons.Default.Settings
            }

        }
    }
}

@Composable
fun customBoxText(text: String) {
    return Text(text = text, color = Color.White, textAlign = TextAlign.Center, fontSize = 16.sp)
}