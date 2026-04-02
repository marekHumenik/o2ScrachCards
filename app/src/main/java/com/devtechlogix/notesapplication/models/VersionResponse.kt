package com.devtechlogix.notesapplication.models

import com.google.gson.annotations.SerializedName

data class VersionResponse(
    @SerializedName("ios")
    val ios: String,

    @SerializedName("iosTM")
    val iosTM: String,

    @SerializedName("iosRA")
    val iosRA: String,

    @SerializedName("iosRA_2")
    val iosRA_2: String,

    @SerializedName("android")
    val android: String,

    @SerializedName("androidTM")
    val androidTM: String,

    @SerializedName("androidRA")
    val androidRA: String
)
