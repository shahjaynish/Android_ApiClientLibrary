package com.ext.apiclient.util

import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

object MultipartHelper {

    fun fileToMultipart(
        key: String,
        file: File
    ): MultipartBody.Part {

        val requestBody = file.asRequestBody("*/*".toMediaTypeOrNull())

        return MultipartBody.Part.createFormData(
            name = key,
            filename = file.name,
            body = requestBody
        )
    }
}
