package com.example.isalmi.on_boarding.UI

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeGesturesPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.isalmi.R
import com.example.isalmi.on_boarding.view_model.OnBoardingViewModel
import com.example.isalmi.pref_manager.PrefsManager

@Composable
fun OnBoardingScreen(
    viewModel: OnBoardingViewModel = viewModel(
        factory = OnBoardingViewModel.OnBoardingViewModelFactory(
            prefsManager = PrefsManager(LocalContext.current)
        )
    ),
    navController: NavController,
) {

    val state by viewModel.uiState.collectAsState()
    val PagerState = rememberPagerState(
        pageCount = { state.pages.size },
        initialPage = 0,
    )


    LaunchedEffect(Unit) {
        viewModel.navigateToHome.collect {
            navController.navigate("main_app") {
                popUpTo("onboarding") { inclusive = true }
            }
        }
    }

    LaunchedEffect(state.currentPageIndex) {
        PagerState.animateScrollToPage(
            state.currentPageIndex, animationSpec = tween(
                durationMillis = 600,
                easing = FastOutSlowInEasing
            )
        )
    }
    LaunchedEffect(PagerState.currentPage) {
        viewModel.onPageChanged(PagerState.currentPage)
    }
    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { }
        Column(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.isalmi_logo),
                contentDescription = "IsamiAppLogo",
                modifier = Modifier.padding(30.dp)
            )
            HorizontalPager(
                modifier = Modifier.weight(1f),
                state = PagerState,

                ) { pageIndex ->
                val currentPageData = state.pages[pageIndex]
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = currentPageData.imgRes),
                        contentDescription = "Image$currentPageData",
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(300.dp),
                    )
                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )
                    Text(
                        "${currentPageData.pageFirstTitle}",
                        color = Color(0xffE2BE7F),
                        textAlign = TextAlign.Center,
                        fontSize = 30.sp
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )
                    if (currentPageData.pageSecTitle != null) {
                        Text(
                            "${currentPageData.pageSecTitle}",
                            color = Color(0xffE2BE7F),
                            textAlign = TextAlign.Center,
                            fontSize = 20.sp
                        )

                    }
                }
            }


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .safeGesturesPadding()
            ) {
                if (state.currentPageIndex != 0) {
                    TextButton(onClick = {
                        viewModel.moveToPreviousPage()
                    }) {
                        Text(
                            "Back",
                            color = Color(0xffE2BE7F),
                            fontSize = 20.sp

                        )
                    }
                }
                Spacer(Modifier.weight(1f))
                TextButton(onClick = {
                    viewModel.moveToNextPage()
                }) {
                    Text(
                        "Next",
                        color = Color(0xffE2BE7F),
                        fontSize = 20.sp
                    )
                }
            }
        }

    }
}