package com.ondrejkuban.monetanbaapp.data.remote

import com.ondrejkuban.monetanbaapp.BuildConfig

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request()
                .newBuilder()
                .addHeader("Authorization", BuildConfig.BALLDONTLIE_API_KEY)
                .build()

            chain.proceed(request)
        }
        .build()

    val api: BalldontlieApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.balldontlie.io/v1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BalldontlieApi::class.java)
    }
}
