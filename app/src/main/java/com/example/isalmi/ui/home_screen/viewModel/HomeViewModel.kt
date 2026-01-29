package com.example.isalmi.ui.home_screen.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.isalmi.app_repo.AppRepo
import com.example.isalmi.ui.data_classes.SuraData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val appRepo: AppRepo
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())

    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val allQuranData: List<SuraData> = appRepo.getAllSurahs()
            _uiState.update { currentState ->
                currentState.copy(
                    quranList = allQuranData,
                )
            }

//            pr
        }
    }


    override fun onCleared() {
        super.onCleared()

        println("The Home Viow Model is done @@@@@")
    }
}