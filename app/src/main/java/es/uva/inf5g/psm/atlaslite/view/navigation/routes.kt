package es.uva.inf5g.psm.atlaslite.view.navigation

sealed class routes(val route: String) {
    data object Explore : routes("explore_screen")
    data object Detail : routes("detail_screen")
    data object Favorites : routes("favorites_screen")
    data object Quiz : routes("quiz_screen")
    data object Compare : routes("compare_screen")
}