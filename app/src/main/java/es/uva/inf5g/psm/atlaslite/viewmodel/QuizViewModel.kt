package es.uva.inf5g.psm.atlaslite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.uva.inf5g.psm.atlaslite.model.data.Country
import es.uva.inf5g.psm.atlaslite.model.repository.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class QuizViewModel(private val repository: CountryRepository) : ViewModel(){

    // PAISES PARA EL JUEGO ( LISTA PRIVADA)
    private var allCountries: List<Country> = emptyList()

    private val _quizState = MutableStateFlow(QuizState())
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    init {
        loadDataAndStartGame()
    }
    // INICIO DEL JUEGO
    private fun loadDataAndStartGame() {
        viewModelScope.launch {
            // DATOS DE API
            val list = repository.getCountriesFromApi()

            if (list.isNotEmpty()) {
                allCountries = list
                // PRIMERA PREGUTA
                _quizState.value = _quizState.value.copy(loading = false)
                generateQuestion()
            } else {
                _quizState.value = _quizState.value.copy(loading = false)
            }
        }
    }
    // GENERACION PREGUNTA
    fun generateQuestion() {
        if (allCountries.size < 4) return

        // 4 AL AZAR Y UNO CORECTA
        val options = allCountries.asSequence().shuffled().take(4).toList()
        val correct = options.random()

        _quizState.value = _quizState.value.copy(
            currentQuestion = correct,
            options = options,
            isAnswered = false
        )
    }
    // VALIDACION DE RESPUESTA
    fun checkAnswer(selected: Country) {
        val isCorrect = selected == _quizState.value.currentQuestion
        val newScore = if (isCorrect) _quizState.value.score + 1 else _quizState.value.score

        _quizState.value = _quizState.value.copy(
            score = newScore,
            isAnswered = true,
            lastAnswerCorrect = isCorrect
        )
    }
    // RESET DEL JUEGO
    fun resetGame() {
        _quizState.value = _quizState.value.copy(
            score = 0,
            isAnswered = false,
            lastAnswerCorrect = false
        )
        generateQuestion()
    }

}