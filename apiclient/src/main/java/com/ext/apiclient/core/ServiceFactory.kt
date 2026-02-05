package com.ext.apiclient.core

object ServiceFactory {

    fun <T> create(service: Class<T>): T {
        return ApiClient.getRetrofit().create(service)
    }
}
