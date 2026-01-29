package com.example.isalmi.ui.custom_composes

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.isalmi.ui.data_classes.SuraData

fun LazyListScope.homeQuranList(quranList: List<SuraData>, onItemClick: (suraId: Int) -> Unit) {

    println("The List Size is ${quranList.size}")
    items(
        count = quranList.size,
    ) { index ->
        quranListItem(quranList[index], onItemClick = {
            onItemClick(it)
            println("Sura List Clicked ${quranList[index].name}")
        })
        HorizontalDivider(
            Modifier.padding(horizontal = 32.dp)
        )
    }
}