package com.devtechlogix.notesapplication.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class ScratchCard(
    val idx: Int,
    var uuid: UUID?,
    val description: String,
    val versionCodeActivation: Boolean
) : Parcelable
