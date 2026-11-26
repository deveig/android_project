package com.example.foodmanager.ui.theme

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

class SettingsSerializer : Serializer<FoodSettings> {

    override val defaultValue: FoodSettings = FoodSettings(newFood = Food())

    override suspend fun readFrom(input: InputStream): FoodSettings =
        try {
            Json.decodeFromString<FoodSettings>(
                input.readBytes().decodeToString()
            )
        } catch (serialization: SerializationException) {
            throw CorruptionException("Unable to read Settings", serialization)
        }

    override suspend fun writeTo(t: FoodSettings, output: OutputStream) {
        output.write(
            Json.encodeToString(t)
                .encodeToByteArray()
        )
    }

}
