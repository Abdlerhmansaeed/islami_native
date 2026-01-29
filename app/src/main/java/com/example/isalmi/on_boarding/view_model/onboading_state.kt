package com.example.isalmi.on_boarding.view_model

import com.example.isalmi.on_boarding.data.OnBoardingPageData

data class OnboardingUiState(
    val pages: List<OnBoardingPageData> = emptyList(),
    val currentPageIndex: Int = 0
)