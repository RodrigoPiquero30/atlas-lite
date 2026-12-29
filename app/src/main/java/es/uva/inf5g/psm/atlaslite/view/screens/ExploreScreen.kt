package es.uva.inf5g.psm.atlaslite.view.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import es.uva.inf5g.psm.atlaslite.model.data.Country
import es.uva.inf5g.psm.atlaslite.viewmodel.ApiState
import es.uva.inf5g.psm.atlaslite.viewmodel.ExploreViewModel
import es.uva.inf5g.psm.atlaslite.viewmodel.FavoritesViewModel

@Composable
fun ExploreScreen(
    exploreVM: ExploreViewModel,
    favVM: FavoritesViewModel,
    onCountryClick: (Country) -> Unit
) {
    val state by exploreVM.apiState.collectAsState()
    val favorites by favVM.favorites.collectAsState(initial = emptyList())
    var searchText by remember { mutableStateOf("") }

    // OBTENCION LISTA DE PAISES
    val allCountries = (state as? ApiState.Success)?.countries ?: emptyList()

    // FILTRO DE BUSQUEDA
    val filteredCountries = if (searchText.isBlank()) {
        allCountries
    } else {
        allCountries.filter { it.name.contains(searchText, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            .padding(16.dp)
    ) {
        // BARRA DE BÚSQUEDA SUPERIOR
        TextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("Buscar país...", color = Color.Gray) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
            shape = RoundedCornerShape(16.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                disabledContainerColor = MaterialTheme.colorScheme.surface,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            singleLine = true
        )

        // LISTA DE PAÍSES
        if (state is ApiState.Loading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(filteredCountries) { country ->
                    val isFavorite = favorites.any { it.name == country.name }

                    ExploreItemCard(
                        country = country,
                        isFavorite = isFavorite,
                        onClick = { onCountryClick(country) },
                        onToggleFav = { favVM.toggleFavorite(country) }
                    )
                }
            }
        }
    }
}

// COMPONENTE DE TARJETA DE CADA PAIS
@Composable
fun ExploreItemCard(
    country: Country,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFav: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // BANDERA PAIS
            Card(
                shape = RoundedCornerShape(8.dp),
                elevation = CardDefaults.cardElevation(2.dp),
                modifier = Modifier.size(80.dp, 50.dp)
            ) {
                AsyncImage(
                    model = country.flagUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(Modifier.width(16.dp))

            // TEXTO DE INFORMACION
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = country.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (country.capital.isNotBlank()) country.capital else "Sin capital",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }

            // ICONO DE CORAZÓN
            IconButton(onClick = onToggleFav) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorito",
                    tint = if (isFavorite) Color(0xFFC62828) else Color.Gray
                )
            }
        }
    }
}