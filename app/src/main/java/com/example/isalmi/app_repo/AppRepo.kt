package com.example.isalmi.app_repo

import android.content.Context
import com.example.isalmi.ui.data_classes.FehresData
import com.example.isalmi.ui.data_classes.SuraData
import com.example.isalmi.ui.data_classes.SurahDetailsData
import com.example.isalmi.ui.data_classes.SurahDetailsResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import javax.inject.Inject

class AppRepo @Inject constructor(@ApplicationContext private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }

    fun getAllSurahs(): List<SuraData> {
        return try {
            val jsonString = context.assets.open("fehres.json")
                .bufferedReader()
                .use { it.readText() }

            val response = json.decodeFromString<FehresData>(jsonString)

            println("Data Returned")
            response.data


        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }


    suspend fun getSuraData(suraNumber: Int): List<SurahDetailsData>? {
        return withContext(Dispatchers.IO) {
            try {
                val fileName = "Quran/s$suraNumber.json"

                val jsonString =
                    context.assets.open(fileName).bufferedReader().use { it.readText() }
                val response = json.decodeFromString<SurahDetailsResponse>(jsonString)
                response.data

            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }
}