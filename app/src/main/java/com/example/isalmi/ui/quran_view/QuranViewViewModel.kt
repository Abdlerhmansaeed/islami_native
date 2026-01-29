package com.example.isalmi.ui.quran_view

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.isalmi.app_repo.AppRepo
import com.example.isalmi.ui.data_classes.SurahDetailsData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuranViewViewModel @Inject constructor(
    private val appRepo: AppRepo,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val surahNumber: Int = checkNotNull(savedStateHandle["surahId"])
    private val _surahData = MutableStateFlow<List<SurahDetailsData>?>(null)
    val surahData = _surahData.asStateFlow()

    init {
        viewModelScope.launch {
            val data = appRepo.getSuraData(suraNumber = surahNumber)
            _surahData.value = data
        }
        println("The Sura Data in ViewModel is ${_surahData.value}")
    }
}