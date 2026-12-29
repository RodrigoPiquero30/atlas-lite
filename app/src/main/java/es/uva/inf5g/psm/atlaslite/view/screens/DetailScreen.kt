package es.uva.inf5g.psm.atlaslite.view.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import es.uva.inf5g.psm.atlaslite.model.data.Country

@Composable
fun DetailScreen(country: Country, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // CABECERA
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Volver") }
            Text(country.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 8.dp))
        }

        Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 8.dp)) {
            // BANDERA PAIS
            Card(
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                modifier = Modifier.fillMaxWidth().height(220.dp)
            ) {
                AsyncImage(country.flagUrl, null, Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds)
            }

            Spacer(Modifier.height(24.dp))

            // TARJETA DE DATOS PAIS
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(4.dp),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("Información", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))

                    DetailRow("Capital", country.capital)
                    Divider(Modifier.padding(vertical = 8.dp), color = Color.LightGray.copy(alpha = 0.3f))
                    DetailRow("Población", "${country.population}")
                    Divider(Modifier.padding(vertical = 8.dp), color = Color.LightGray.copy(alpha = 0.3f))
                    DetailRow("Región", country.region)
                    Divider(Modifier.padding(vertical = 8.dp), color = Color.LightGray.copy(alpha = 0.3f))
                    DetailRow("Moneda", country.currency)
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, textAlign = TextAlign.End, modifier = Modifier.padding(start = 16.dp).weight(1f))
    }
}