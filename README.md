## Android API Client Library
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)
---

A lightweight, professional, and reusable **Android Kotlin Networking SDK** built on top of **Retrofit + OkHttp**.

This library helps developers integrate API communication easily with:

- Simple initialization
- Token support
- Safe API calls
- Clean response handling
- Multipart file upload support

---

### Features

- Retrofit + OkHttp Client Setup  
- Builder-style Initialization  
- Authorization Token Support  
- Logging Enable/Disable Option  
- Safe API Call Wrapper (`Success/Error`)  
- No Retrofit Boilerplate in App  
- Multipart File Upload Support 

---

## Installation (JitPack)

### 1️⃣ Add JitPack to your **root `settings.gradle` or `build.gradle`**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```
### Add Dependency
```
dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_ApiClientLibrary:1.0.0'
	}
```

---

### Usage

Initialize the library once inside your Application class or MainActivity:
```kotlin
ApiClient.initialize {
    baseUrl = "https://yourapi.com/"
    token = "Bearer YOUR_TOKEN"   // Optional
    enableLogging = true          // Optional
}
```

Define your own API interface in your app module:
```kotlin
interface MyApiService {

    @GET("users")
    suspend fun getUsers(): List<User>
}
```

Create the service using the library:
```kotlin
val api = ServiceFactory.create(MyApiService::class.java)
```

**Safe API Calls**

This library provides a crash-free safeApiCall() wrapper.

```kotlin
lifecycleScope.launch {

    val result = safeApiCall {
        api.getUsers()
    }

    when(result) {

        is ApiResponse.Success -> {
            Log.d("API", "Users: ${result.data}")
        }

        is ApiResponse.Error -> {
            Log.e("API", "Error: ${result.message}")
        }
    }
}
```

The library returns results as:
```kotlin
ApiResponse.Success(data)
ApiResponse.Error(message, code)
```

Just pass your token during initialization:
```kotlin
ApiClient.initialize {
    baseUrl = "https://yourapi.com/"
    token = "Bearer abc123"
}
```

**Multipart File Upload Support**

Step 1: Define Upload API
```kotlin
@Multipart
@POST("upload")
suspend fun uploadProfileImage(
    @Part image: MultipartBody.Part,
    @Part("userId") userId: RequestBody
): UploadResponse
```

Step 2: Convert File to Multipart
```kotlin
val file = File("/storage/emulated/0/Download/profile.jpg")

val imagePart = MultipartHelper.fileToMultipart("image", file)

val userIdBody = RequestBodyHelper.toText("101")
```

Step 3: Upload Safely
```kotlin
val result = safeApiCall {
    api.uploadProfileImage(imagePart, userIdBody)
}
```

---

## 🚀 Full Demo Usage (MainActivity)

Below is a complete example showing how to use all major features of this library:

- Initialization  
- Token Support  
- Safe API Calls  
- Response Handling  
- Multipart Upload  

---

### MainActivity Example

```kotlin
package com.example.demo

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.ext.apiclient.core.ApiClient
import com.ext.apiclient.core.ServiceFactory
import com.ext.apiclient.network.ApiResponse
import com.ext.apiclient.network.safeApiCall
import com.ext.apiclient.util.MultipartHelper
import com.ext.apiclient.util.RequestBodyHelper
import kotlinx.coroutines.launch
import java.io.File

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Step 1: Initialize API Client Library
        ApiClient.initialize {
            baseUrl = "https://jsonplaceholder.typicode.com/"
            token = "Bearer YOUR_TOKEN"     // Optional
            enableLogging = true            // Optional
        }

        // Step 2: Create API Service
        val api = ServiceFactory.create(MyApiService::class.java)

        // Step 3: Safe GET Request Example
        lifecycleScope.launch {

            Log.d("DEMO", "Fetching Users...")

            val usersResult = safeApiCall {
                api.getUsers()
            }

            when (usersResult) {

                is ApiResponse.Success -> {
                    Log.d("DEMO", "Users Loaded Successfully ✅")

                    usersResult.data.forEach {
                        Log.d("DEMO", "User: ${it.name} | ${it.email}")
                    }
                }

                is ApiResponse.Error -> {
                    Log.e("DEMO", "Error: ${usersResult.message}")
                }
            }
        }

        // Step 4: Multipart Upload Example
        lifecycleScope.launch {

            Log.d("DEMO", "Uploading File...")

            val file = File("/storage/emulated/0/Download/profile.jpg")

            // Convert file into MultipartBody.Part
            val imagePart = MultipartHelper.fileToMultipart(
                key = "image",
                file = file
            )

            // Extra form field
            val userIdBody = RequestBodyHelper.toText("101")

            val uploadResult = safeApiCall {
                api.uploadProfileImage(imagePart, userIdBody)
            }

            when (uploadResult) {

                is ApiResponse.Success -> {
                    Log.d("DEMO", "Upload Successful")
                    Log.d("DEMO", "Response: ${uploadResult.data}")
                }

                is ApiResponse.Error -> {
                    Log.e("DEMO", "Upload Failed ${uploadResult.message}")
                }
            }
        }
    }
}
```

**API Interface Example**

```kotlin
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.*

interface MyApiService {

    // GET Request Example
    @GET("users")
    suspend fun getUsers(): List<User>

    // Multipart Upload Example
    @Multipart
    @POST("upload")
    suspend fun uploadProfileImage(
        @Part image: MultipartBody.Part,
        @Part("userId") userId: RequestBody
    ): UploadResponse
}
```

**Data Models Example**

```kotlin
data class User(
    val id: Int,
    val name: String,
    val email: String
)

data class UploadResponse(
    val success: Boolean,
    val message: String,
    val imageUrl: String?
)
```

**Output in Logcat**

```kotlin
Fetching Users...
Users Loaded Successfully ✅
User: Leanne Graham | Sincere@april.biz

Uploading File...
Upload Successful ✅
Response: { success=true, imageUrl="..." }
```

---

### License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```
