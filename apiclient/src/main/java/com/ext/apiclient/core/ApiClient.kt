package com.ext.apiclient.core

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    private lateinit var retrofit: Retrofit
    private lateinit var config: ApiConfig

    fun initialize(block: ApiConfig.() -> Unit) {

        config = ApiConfig().apply(block)

        require(config.baseUrl.isNotEmpty()) {
            "Base URL must not be empty"
        }

        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (config.enableLogging)
                HttpLoggingInterceptor.Level.BODY
            else
                HttpLoggingInterceptor.Level.NONE
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                config.token?.let {
                    request.addHeader("Authorization", it)
                }
                chain.proceed(request.build())
            }
            .build()

        retrofit = Retrofit.Builder()
            .baseUrl(config.baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    internal fun getRetrofit(): Retrofit {
        if (!::retrofit.isInitialized) {
            throw IllegalStateException("ApiClient not initialized. Call initialize {} first.")
        }
        return retrofit
    }
}
