package es.uva.inf5g.psm.atlaslite.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import es.uva.inf5g.psm.atlaslite.model.data.Country
import es.uva.inf5g.psm.atlaslite.view.navigation.routes
import es.uva.inf5g.psm.atlaslite.model.repository.CountryRepository
import es.uva.inf5g.psm.atlaslite.view.screens.*
import es.uva.inf5g.psm.atlaslite.viewmodel.AppViewModelFactory
import es.uva.inf5g.psm.atlaslite.viewmodel.ExploreViewModel
import es.uva.inf5g.psm.atlaslite.viewmodel.FavoritesViewModel
import es.uva.inf5g.psm.atlaslite.viewmodel.QuizViewModel

@Composable
fun AtlasApp() {
    val navController = rememberNavController()
    val repository = CountryRepository()
    val factory = AppViewModelFactory(repository)
    val exploreVM: ExploreViewModel = viewModel(factory = factory)
    val favVM: FavoritesViewModel = viewModel(factory = factory)
    val quizVM: QuizViewModel = viewModel(factory = factory)

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),

        bottomBar = {
            if (currentRoute != routes.Detail.route) {
                NavigationBar {
                    listOf(
                        Triple(routes.Explore, Icons.Default.Public, "Explorar"),
                        Triple(routes.Favorites, Icons.Default.Favorite, "Favoritos"),
                        Triple(routes.Quiz, Icons.Default.Quiz, "Quiz"),
                        Triple(routes.Compare, Icons.Default.CompareArrows, "Comparar")
                    ).forEach { (screen, icon, label) ->
                        NavigationBarItem(
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(icon, contentDescription = null) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = routes.Explore.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(routes.Explore.route) {
                ExploreScreen(exploreVM, favVM) { country ->
                    navController.currentBackStackEntry?.savedStateHandle?.set("country", country)
                    navController.navigate(routes.Detail.route)
                }
            }
            composable(routes.Detail.route) {
                val country = navController.previousBackStackEntry?.savedStateHandle?.get<Country>("country")
                if (country != null) {
                    DetailScreen(country) { navController.popBackStack() }
                }
            }
            composable(routes.Favorites.route) {
                FavoritesScreen(favVM) { country ->
                    navController.currentBackStackEntry?.savedStateHandle?.set("country", country)
                    navController.navigate(routes.Detail.route)
                }
            }
            composable(routes.Quiz.route) { QuizScreen(quizVM) }
            composable(routes.Compare.route) { CompareScreen(exploreVM) }
        }
    }
}