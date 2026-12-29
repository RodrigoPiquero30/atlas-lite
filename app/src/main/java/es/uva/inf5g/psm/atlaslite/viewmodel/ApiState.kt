package es.uva.inf5g.psm.atlaslite.viewmodel

import es.uva.inf5g.psm.atlaslite.model.data.Country

sealed class ApiState {
    data object Loading : ApiState()
    data class Success(val countries: List<Country>) : ApiState()
    data class Error(val msg: String) : ApiState()
}