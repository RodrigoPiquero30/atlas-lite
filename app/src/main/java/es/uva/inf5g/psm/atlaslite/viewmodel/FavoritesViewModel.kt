package es.uva.inf5g.psm.atlaslite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.uva.inf5g.psm.atlaslite.model.data.Country
import es.uva.inf5g.psm.atlaslite.model.repository.CountryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(private val repository: CountryRepository) : ViewModel() {

    val favorites = repository.getFavoritesStream()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // LOGICA DEL BOTON CORAZON
    fun toggleFavorite(country: Country) {
        viewModelScope.launch {
            val isFav = favorites.value.any { it.name == country.name }
            if (isFav) {
                repository.removeFavorite(country.name)
            } else {
                repository.addFavorite(country)
            }
        }
    }
}