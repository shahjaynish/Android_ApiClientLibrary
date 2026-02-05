package com.ext.apiclient.network

import retrofit2.HttpException

suspend fun <T> safeApiCall(
    call: suspend () -> T
): ApiResponse<T> {
    return try {
        ApiResponse.Success(call())
    } catch (e: HttpException) {
        ApiResponse.Error(
            message = e.message(),
            code = e.code()
        )
    } catch (e: Exception) {
        ApiResponse.Error(
            message = e.localizedMessage ?: "Unknown error"
        )
    }
}
