package es.uva.inf5g.psm.atlaslite.viewmodel

import es.uva.inf5g.psm.atlaslite.model.data.Country

data class QuizState(
    val loading: Boolean = true,
    val currentQuestion: Country? = null,
    val options: List<Country> = emptyList(),
    val score: Int = 0,
    val isAnswered: Boolean = false,
    val lastAnswerCorrect: Boolean = false
)