package com.example.photosmart.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MarPhoto(
    val id: String,
    @SerialName(value = "img_src")
    val imgSrc: String
)
