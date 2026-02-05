package com.ext.android_apiclientlibrary

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.ext.apiclient.core.ApiClient
import com.ext.apiclient.core.ServiceFactory
import com.ext.apiclient.network.ApiResponse
import com.ext.apiclient.network.safeApiCall
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        ApiClient.initialize {
            baseUrl = "https://jsonplaceholder.typicode.com/"
            enableLogging = true
        }

        // ✅ Create API Service using Library
        val api = ServiceFactory.create(ApiService::class.java)

        // ✅ Call API safely
        lifecycleScope.launch {

            when (val result = safeApiCall { api.getUsers() }) {

                is ApiResponse.Success -> {
                    Log.d("LIB_TEST", "Users Loaded Successfully ✅")

                    result.data.forEach {
                        Log.d("LIB_TEST", "User: ${it.name} | ${it.email}")
                    }
                }

                is ApiResponse.Error -> {
                    Log.e("LIB_TEST", "Error: ${result.message}")
                }
            }
        }
    }
}