package br.com.afya.letramentodigital.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

/** API pública de demonstração. Os posts são apresentados como conteúdo externo de apoio. */
data class RemotePost(val id: Int, val title: String, val body: String)

interface TipApi {
    @GET("posts?_limit=5")
    suspend fun getCommunityContent(): List<RemotePost>

    companion object {
        fun create(): TipApi = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TipApi::class.java)
    }
}
