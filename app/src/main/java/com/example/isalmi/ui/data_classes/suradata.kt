package com.example.isalmi.ui.data_classes

import kotlinx.serialization.Serializable

@Serializable
data class SurahDetailsResponse(
    val code: Int,
    val status: String,
    val data: List<SurahDetailsData> // الـ JSON بيبدأ بلستة جوه الـ data
)


@kotlinx.serialization.Serializable
data class SurahDetailsData(
    val number: Int,
    val name: String,
    val englishName: String,
    val englishNameTranslation: String,
    val revelationType: String,
    val numberOfAyahs: Int,
    val ayahs: List<AyahData>, // لستة الآيات
    val edition: EditionData // معلومات الطبعة
)


@kotlinx.serialization.Serializable
data class AyahData(
    val number: Int,
    val text: String,
    val numberInSurah: Int,
    val juz: Int,
    val manzil: Int,
    val page: Int,
    val ruku: Int,
    val hizbQuarter: Int,
    val sajda: Boolean
)


@kotlinx.serialization.Serializable
data class EditionData(
    val identifier: String,
    val language: String,
    val name: String,
    val englishName: String,
    val format: String,
    val type: String,
    val direction: String
)