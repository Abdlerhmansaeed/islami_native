package com.example.isalmi.ui.home_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.isalmi.R
import com.example.isalmi.ui.custom_composes.CustomTextField
import com.example.isalmi.ui.custom_composes.LastOpenedSuraBox
import com.example.isalmi.ui.custom_composes.homeQuranList
import com.example.isalmi.ui.home_screen.viewModel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onItemClick: (suraId: Int) -> Unit
) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.home_background),
            contentDescription = "Home Background",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.isalmi_logo),
                        contentDescription = "Islami Logo",
                        contentScale = ContentScale.Fit
                    )
                }
            }

            // العنصر 2: البحث
            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    CustomTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = "",
                        onValueChange = {},
                        hint = "ابحث عن سورة أو آية أو كلمة"
                    )
                }
            }

            item {
                Text(
                    text = "آخر قراءاتك", color = Color.White,

                    modifier = Modifier.padding(start = 16.dp, top = 8.dp)
                )
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(count = 10) {
                        LastOpenedSuraBox(Modifier)
                    }
                }
            }
            homeQuranList(quranList = state.quranList, onItemClick = onItemClick)

        }
    }
}