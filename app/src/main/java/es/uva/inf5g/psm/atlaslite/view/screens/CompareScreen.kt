package es.uva.inf5g.psm.atlaslite.view.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import es.uva.inf5g.psm.atlaslite.model.data.Country
import es.uva.inf5g.psm.atlaslite.viewmodel.ApiState
import es.uva.inf5g.psm.atlaslite.viewmodel.ExploreViewModel

val ColorWin = Color(0xFF2E7D32)
val ColorLose = Color(0xFFC62828)

@Composable
fun CompareScreen(exploreVM: ExploreViewModel) {
    val state by exploreVM.apiState.collectAsState()
    var countryA by remember { mutableStateOf<Country?>(null) }
    var countryB by remember { mutableStateOf<Country?>(null) }
    var showDialogA by remember { mutableStateOf(false) }
    var showDialogB by remember { mutableStateOf(false) }

    val countries = (state as? ApiState.Success)?.countries ?: emptyList()

    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            .padding(16.dp)
    ) {
        Text(
            "COMPARADOR DE CIUDADES",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // CABECERA DE SELECCIÓN
        Row(
            Modifier.fillMaxWidth().height(140.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CountrySelectorCard(countryA, Modifier.weight(1f)) { showDialogA = true }

            Box(
                Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.primary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("VS", color = Color.White, fontWeight = FontWeight.Bold)
            }

            CountrySelectorCard(countryB, Modifier.weight(1f)) { showDialogB = true }
        }

        Spacer(Modifier.height(24.dp))

        // TABLA DE DATOS
        if (countryA != null && countryB != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(4.dp),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(20.dp)) {

                    NumberCompareRow("Población", countryA!!.population, countryB!!.population)
                    Divider(Modifier.padding(vertical = 12.dp), color = Color.LightGray.copy(alpha = 0.3f))

                    NumberCompareRow("Área (km²)", countryA!!.area, countryB!!.area)

                    Divider(Modifier.padding(vertical = 16.dp))

                    InfoRow("Región", countryA!!.region, countryB!!.region)
                    InfoRow("Continente", countryA!!.continent, countryB!!.continent)
                    InfoRow("Moneda", countryA!!.currency, countryB!!.currency)
                }
            }
        } else {
            Box(Modifier.fillMaxSize().weight(1f), contentAlignment = Alignment.Center) {
                Text(
                    "Selecciona dos países arriba\npara comparar sus datos",
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )
            }
        }
    }

    if (showDialogA) SelectorDialog(countries) { countryA = it; showDialogA = false }
    if (showDialogB) SelectorDialog(countries) { countryB = it; showDialogB = false }
}

// CASILLA SELECION PAIS

@Composable
fun CountrySelectorCard(country: Country?, modifier: Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier
                .size(100.dp, 70.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(16.dp))
        ) {
            if (country != null) {
                AsyncImage(
                    model = country.flagUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(Modifier.fillMaxSize().background(Color.LightGray), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Add, null, tint = Color.White)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = country?.name ?: "Seleccionar",
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            fontWeight = FontWeight.Bold
        )
    }
}

// LOGICA PARA GANADOR
@Composable
fun <T : Number> NumberCompareRow(label: String, valA: T, valB: T) {
    val a = valA.toDouble()
    val b = valB.toDouble()

    val colorA = if (a > b) ColorWin else if (a < b) ColorLose else Color.Black
    val colorB = if (b > a) ColorWin else if (b < a) ColorLose else Color.Black

    val weightA = if (a >= b) FontWeight.Bold else FontWeight.Normal
    val weightB = if (b >= a) FontWeight.Bold else FontWeight.Normal

    Column(Modifier.fillMaxWidth()) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                formatNumber(a),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = weightA,
                color = colorA
            )
            Text(
                formatNumber(b),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = weightB,
                color = colorB
            )
        }
    }
}

fun formatNumber(num: Double): String {
    return if (num % 1.0 == 0.0) {
        num.toLong().toString()
    } else {
        String.format("%.1f", num)
    }
}

@Composable
fun InfoRow(label: String, valA: String, valB: String) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(valA, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
        Text(label.uppercase(), modifier = Modifier.weight(0.8f), style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.Center, color = Color.Gray)
        Text(valB, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.End, color = MaterialTheme.colorScheme.tertiary)
    }
}

// VENTANA EMERGENTE
@Composable
fun SelectorDialog(list: List<Country>, onSelect: (Country) -> Unit) {
    AlertDialog(onDismissRequest = {}, confirmButton = {}, text = {
        LazyColumn(Modifier.height(400.dp)) {
            items(list) {
                Row(
                    Modifier.fillMaxWidth().clickable { onSelect(it) }.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(it.flagUrl, null, Modifier.size(40.dp, 25.dp).clip(RoundedCornerShape(4.dp)), contentScale = ContentScale.Crop)
                    Spacer(Modifier.width(16.dp))
                    Text(it.name)
                }
                Divider(color = Color.LightGray.copy(alpha = 0.5f))
            }
        }
    })
}

