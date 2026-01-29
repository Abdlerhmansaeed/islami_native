package com.example.isalmi.ui.data_classes

import kotlinx.serialization.Serializable

@Serializable
data class SuraData(
    val englishName: String,
    val englishNameTranslation: String,
    val name: String,
    val number: Int,
    val numberOfAyahs: Int,
    val revelationType: String
)