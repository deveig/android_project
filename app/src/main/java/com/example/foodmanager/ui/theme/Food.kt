package com.example.foodmanager.ui.theme

import android.os.Build
import androidx.annotation.RequiresApi
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.LocalDate
import java.time.LocalDate.now
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
class Food {
    @OptIn(ExperimentalUuidApi::class)
    var id = Uuid.random().toString()

    var name = ""
    var icon = ""
    var quantity = 0

    @RequiresApi(Build.VERSION_CODES.O)
    @Serializable(with = LocalDateSerializer::class)
    var expiryDate: LocalDate? = now()
    var storageTemperature = 0.0
    var dishType = ""

}