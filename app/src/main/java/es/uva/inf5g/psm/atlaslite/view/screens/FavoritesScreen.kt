package es.uva.inf5g.psm.atlaslite.view.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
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
import es.uva.inf5g.psm.atlaslite.viewmodel.FavoritesViewModel

@Composable
fun FavoritesScreen(viewModel: FavoritesViewModel, onCountryClick: (Country) -> Unit) {
    val favorites by viewModel.favorites.collectAsState(initial = emptyList())

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "MIS PAISES FAVORITOS",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (favorites.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.FavoriteBorder, null, Modifier.size(64.dp), tint = Color.Gray)
                    Spacer(Modifier.height(16.dp))
                    Text("Aún no tienes favoritos", color = Color.Gray)
                }
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(favorites) { country ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onCountryClick(country) },
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            // BANDERA PAIS
                            Card(shape = RoundedCornerShape(8.dp), modifier = Modifier.size(80.dp, 50.dp)) {
                                AsyncImage(country.flagUrl, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                            }
                            Spacer(Modifier.width(16.dp))

                            // TEXTO PAIS
                            Column(Modifier.weight(1f)) {
                                Text(country.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(country.capital, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                            }

                            // ICONO DE CORAZÓN
                            IconButton(onClick = { viewModel.toggleFavorite(country) }) {
                                Icon(Icons.Default.Favorite, null, tint = Color(0xFFC62828))
                            }
                        }
                    }
                }
            }
        }
    }
}