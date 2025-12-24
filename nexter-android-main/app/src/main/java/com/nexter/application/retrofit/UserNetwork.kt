package com.nexter.application.retrofit

import com.google.gson.GsonBuilder
import com.nexter.application.common.Constant
import com.nexter.application.common.SharedPref
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


object UserNetwork {

var sharePref=SharedPref
    private lateinit var retrofitStripe: Retrofit
    private lateinit var REST_CLIENT: ApiInterface


    val retrofit: ApiInterface by lazy {

        val interceptor = HttpLoggingInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY
        val client = OkHttpClient.Builder().addInterceptor(interceptor)
            .addNetworkInterceptor(header!!)
            .connectTimeout(50, TimeUnit.MINUTES)
            .writeTimeout(50, TimeUnit.MINUTES)
            .readTimeout(50, TimeUnit.MINUTES)
            .build()

        val gson = GsonBuilder().setLenient().create()

        Retrofit.Builder()
            .baseUrl(Constant.BASEURL)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(client)
            .build()
            .create(ApiInterface::class.java)
    }


    private var header: Interceptor? = Interceptor { chain ->

        val newRequest: Request = chain.request().newBuilder()
            .header("Authorization", "Bearer ${sharePref.getString(Constant.TOKEN, "").toString()}")
            .build()

        chain.proceed(newRequest)
    }


    fun getStripe(): ApiInterface {
        retrofitStripe = Retrofit.Builder().baseUrl("https://api.stripe.com/v1/").client(
            getOkHttpClient12()
        ).addConverterFactory(GsonConverterFactory.create()).build()
        REST_CLIENT = retrofitStripe.create(ApiInterface::class.java)
        return REST_CLIENT
    }

    fun getOkHttpClient12(): OkHttpClient {
        val httpLoggingInterceptor = HttpLoggingInterceptor()
        httpLoggingInterceptor.level = HttpLoggingInterceptor.Level.BODY
        val builder = OkHttpClient.Builder()
        builder.connectTimeout(5, TimeUnit.MINUTES)
        builder.readTimeout(5, TimeUnit.MINUTES)
        builder.writeTimeout(5, TimeUnit.MINUTES)
        builder.addNetworkInterceptor(httpLoggingInterceptor)
        builder.protocols(listOf(Protocol.HTTP_1_1))
        builder.addInterceptor { chain ->
            val request = chain.request()
            val header = request.newBuilder()
                .header("Authorization", "Bearer ${Constant.stripeKey}")
            val build = header!!.build()
            chain.proceed(build)
        }
        return builder.build()
    }


}