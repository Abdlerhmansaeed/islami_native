package com.example.isalmi.ui.data_classes

import kotlinx.serialization.Serializable

@Serializable
data class FehresData(
    val code: Int,
    val `data`: List<SuraData>,
    val status: String
)