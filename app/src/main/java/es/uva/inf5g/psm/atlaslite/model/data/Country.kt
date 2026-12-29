package es.uva.inf5g.psm.atlaslite.model.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Country(
    val name: String = "",
    val officialName: String = "",
    val flagUrl: String = "",
    val capital: String = "",
    val population: Long = 0,
    val area: Double = 0.0,
    val region: String = "",
    val languages: String = "",
    val currency: String = "",
    val continent: String = "",
    var isFavorite: Boolean = false
) : Parcelable

// CLASE API
data class CountryResponse(
    val name: NameDto,
    val flags: FlagsDto,
    val capital: List<String>?,
    val population: Long,
    val area: Double?,
    val region: String,
    val continents: List<String>?,
    val languages: Map<String, String>?,
    val currencies: Map<String, CurrencyDto>?
)

data class NameDto(val common: String, val official: String)
data class FlagsDto(val png: String)

data class CurrencyDto(val name: String)