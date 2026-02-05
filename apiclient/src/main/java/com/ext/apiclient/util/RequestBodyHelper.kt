package com.ext.apiclient.util

import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody

object RequestBodyHelper {

    fun toText(value: String): RequestBody {
        return value.toRequestBody()
    }
}
