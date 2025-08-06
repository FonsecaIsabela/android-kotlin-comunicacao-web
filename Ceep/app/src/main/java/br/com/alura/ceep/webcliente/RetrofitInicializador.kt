package br.com.alura.ceep.webcliente

import br.com.alura.ceep.webcliente.services.NotasService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class RetrofitInicializador {

    private val cliente by lazy {
        val logging = HttpLoggingInterceptor()
        logging.setLevel(HttpLoggingInterceptor.Level.BODY)
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    private val retrofit : Retrofit = Retrofit.Builder()
        .baseUrl("http://192.168.0.106:8080/")
        .addConverterFactory(MoshiConverterFactory.create())
        .client(cliente)
        .build()

    val notaService: NotasService = retrofit.create(NotasService::class.java)
}