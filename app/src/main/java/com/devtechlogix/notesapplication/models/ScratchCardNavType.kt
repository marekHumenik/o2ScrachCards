package com.devtechlogix.notesapplication.models

import android.os.Bundle
import androidx.navigation.NavType
import com.google.gson.Gson

class ScratchCardNavType : NavType<ScratchCard>(isNullableAllowed = true) {
    override fun get(bundle: Bundle, key: String): ScratchCard? {
        return bundle.getParcelable(key)
    }

    override fun parseValue(value: String): ScratchCard {
        return Gson().fromJson(value, ScratchCard::class.java)
    }

    override fun put(bundle: Bundle, key: String, value: ScratchCard) {
        bundle.putParcelable(key, value)
    }
}

