package com.devtechlogix.notesapplication.api

import com.devtechlogix.notesapplication.models.VersionResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface APIService {
    @GET("version")
    suspend fun getVersion(
        @Query("code") code: String
    ): Response<VersionResponse>
}
