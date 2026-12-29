package es.uva.inf5g.psm.atlaslite.model.repository

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import es.uva.inf5g.psm.atlaslite.model.data.Country
import es.uva.inf5g.psm.atlaslite.model.networkservice.countryService
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class CountryRepository {

    suspend fun getCountriesFromApi(): List<Country> {
        return try {
            val response = countryService.getCountries()
            Log.d("ATLAS_DEBUG", "Descargados ${response.size} países")

            response.map { dto ->
                Country(
                    name = dto.name.common,
                    officialName = dto.name.official,
                    flagUrl = dto.flags.png,
                    capital = dto.capital?.firstOrNull() ?: "Sin capital",
                    population = dto.population,
                    area = dto.area ?: 0.0,
                    region = dto.region,
                    languages = dto.languages?.values?.joinToString(", ") ?: "N/A",
                    currency = dto.currencies?.values?.firstOrNull()?.name ?: "N/A",
                    continent = dto.continents?.firstOrNull() ?: "N/A"
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    // FIREBASE
    private val db = FirebaseFirestore.getInstance()
    private val favoritesCollection = db.collection("atlas_favoritos")

    fun getFavoritesStream(): Flow<List<Country>> = callbackFlow {
        val subscription: ListenerRegistration = favoritesCollection
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val countries = snapshot.toObjects(Country::class.java)
                    trySend(countries)
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun addFavorite(country: Country) {
        try { favoritesCollection.document(country.name).set(country).await() }
        catch (e: Exception) { e.printStackTrace() }
    }

    suspend fun removeFavorite(countryName: String) {
        try { favoritesCollection.document(countryName).delete().await() }
        catch (e: Exception) { e.printStackTrace() }
    }
}