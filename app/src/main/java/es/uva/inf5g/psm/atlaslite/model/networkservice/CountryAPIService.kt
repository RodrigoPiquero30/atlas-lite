package es.uva.inf5g.psm.atlaslite.model.networkservice

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import es.uva.inf5g.psm.atlaslite.model.data.CountryResponse
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

// JSON - kotlin
private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .baseUrl("https://restcountries.com/v3.1/")
    .addConverterFactory(MoshiConverterFactory.create(moshi))
    .build()

val countryService = retrofit.create(CountryApiService::class.java)


// DATOS PEDIDOS API
interface CountryApiService {
    @GET("all?fields=name,flags,capital,population,area,region,continents,languages,currencies")
    suspend fun getCountries(): List<CountryResponse>
}