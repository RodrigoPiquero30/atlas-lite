package es.uva.inf5g.psm.atlaslite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.uva.inf5g.psm.atlaslite.model.repository.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExploreViewModel(private val repository: CountryRepository) : ViewModel() {

    private val _apiState = MutableStateFlow<ApiState>(ApiState.Loading)
    val apiState: StateFlow<ApiState> = _apiState.asStateFlow()

    init {
        loadCountries()
    }

    fun loadCountries() {
        viewModelScope.launch {
            _apiState.value = ApiState.Loading
            val list = repository.getCountriesFromApi()
            if (list.isNotEmpty()) {
                _apiState.value = ApiState.Success(list)
            } else {
                _apiState.value = ApiState.Error("No se pudieron cargar los países. Revisa tu conexión.")
            }
        }
    }
}