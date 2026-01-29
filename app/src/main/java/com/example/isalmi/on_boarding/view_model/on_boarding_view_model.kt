package com.example.isalmi.on_boarding.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.isalmi.R
import com.example.isalmi.on_boarding.data.OnBoardingPageData
import com.example.isalmi.pref_manager.PrefsManager
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OnBoardingViewModel(private val prefsManager: PrefsManager) : ViewModel() {
    private val _uiState = MutableStateFlow(OnboardingUiState())

    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    private val onBoardingDataList = listOf(
        OnBoardingPageData(
            imgRes = R.drawable.on_boarding_image1,
            pageFirstTitle = "Welcome To Islami App",
            pageSecTitle = null,
        ),
        OnBoardingPageData(
            imgRes = R.drawable.onboarding_islami_2,
            pageFirstTitle = "Welcome To Islami",
            pageSecTitle = "We Are Very Excited To Have You In Our Community"
        ),
        OnBoardingPageData(
            imgRes = R.drawable.onboarding_islami_3,
            pageFirstTitle = "Reading the Quran",
            pageSecTitle = "Read, and your Lord is the Most Generous"
        ),
        OnBoardingPageData(
            imgRes = R.drawable.onboarding_islami_4,
            pageFirstTitle = "Bearish",
            pageSecTitle = "Praise the name of your Lord, the Most High"
        ),
        OnBoardingPageData(
            imgRes = R.drawable.onboarding_islami_5,
            pageFirstTitle = "Holy Quran Radio",
            pageSecTitle = "You can listen to the Holy Quran Radio through the application for free and easily"
        ),
    )

    init {
        _uiState.update { currentState ->
            currentState.copy(
                pages = onBoardingDataList
            )
        }
    }

    fun onPageChanged(newPageIndex: Int) {
        _uiState.update { current ->
            current.copy(
                currentPageIndex = newPageIndex
            )
        }
    }

    private val _navigateToHome = MutableSharedFlow<Boolean>()
    val navigateToHome = _navigateToHome.asSharedFlow()

    fun moveToNextPage() {
        viewModelScope.launch {
            val currentIndex = _uiState.value.currentPageIndex
            val lastIndex = _uiState.value.pages.size - 1

            if (currentIndex < lastIndex) {
                onPageChanged(currentIndex + 1)
            } else {
                prefsManager.setOnboardingCompleted()
                _navigateToHome.emit(true)
            }
        }
    }

    fun moveToPreviousPage() {
        _uiState.update { currentState ->
            val prevIndex = currentState.currentPageIndex - 1
            if (prevIndex >= 0) {
                currentState.copy(currentPageIndex = prevIndex)
            } else {
                currentState
            }
        }
    }

    class OnBoardingViewModelFactory(private val prefsManager: PrefsManager) :
        ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(OnBoardingViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return OnBoardingViewModel(prefsManager) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
