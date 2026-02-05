package com.ext.apiclient.core

data class ApiConfig(
    var baseUrl: String = "",
    var token: String? = null,
    var enableLogging: Boolean = true
)
