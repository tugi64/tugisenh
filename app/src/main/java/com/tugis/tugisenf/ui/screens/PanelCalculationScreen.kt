package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanelCalculationScreen() {
    var totalPower by remember { mutableStateOf("") }
    var voltage by remember { mutableStateOf("400") }
    var numberOfCircuits by remember { mutableStateOf("") }
    var selectedPanelType by remember { mutableStateOf("Dağıtım Panosu") }

    var result by remember { mutableStateOf<PanelResult?>(null) }

    val panelTypes = listOf("Dağıtım Panosu", "Ana Dağıtım Panosu", "Alt Dağıtım Panosu", "Kompanzasyon Panosu")

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(padding),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Pano Boyutlandırma",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            ExposedDropdownMenuBox(
                expanded = false,
                onExpandedChange = {}
            ) {
                OutlinedTextField(
                    value = selectedPanelType,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Pano Tipi") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            OutlinedTextField(
                value = totalPower,
                onValueChange = { totalPower = it },
                label = { Text("Toplam Güç (kW)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = voltage,
                onValueChange = { voltage = it },
                label = { Text("Sistem Gerilimi (V)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = numberOfCircuits,
                onValueChange = { numberOfCircuits = it },
                label = { Text("Devre Sayısı") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val power = totalPower.toDoubleOrNull() ?: 0.0
                    val circuits = numberOfCircuits.toIntOrNull() ?: 0
                    result = calculatePanel(power, voltage.toDoubleOrNull() ?: 400.0, circuits, selectedPanelType)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Önerilen Pano Boyutları", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text("Genişlik: ${r.width} mm")
                        Text("Yükseklik: ${r.height} mm")
                        Text("Derinlik: ${r.depth} mm")
                        Text("Önerilen Model: ${r.recommendedModel}")
                        Text("Ana Şalter: ${r.mainBreakerRating} A")
                        Text("Bara Akımı: ${r.busbarRating} A")
                        Text("IP Koruma: ${r.ipRating}")

                        if (r.recommendations.isNotEmpty()) {
                            HorizontalDivider()
                            Text("Öneriler:", fontWeight = FontWeight.Bold)
                            r.recommendations.forEach { Text("• $it") }
                        }
                    }
                }
            }
        }
    }
}

data class PanelResult(
    val width: Int,
    val height: Int,
    val depth: Int,
    val recommendedModel: String,
    val mainBreakerRating: Int,
    val busbarRating: Int,
    val ipRating: String,
    val recommendations: List<String>
)

fun calculatePanel(power: Double, voltage: Double, circuits: Int, panelType: String): PanelResult {
    val current = (power * 1000) / (1.732 * voltage)

    val mainBreaker = when {
        current <= 125 -> 125
        current <= 160 -> 160
        current <= 250 -> 250
        current <= 400 -> 400
        current <= 630 -> 630
        else -> 800
    }

    val busbar = (mainBreaker * 1.25).toInt()

    val (width, height, depth) = when {
        circuits <= 12 -> Triple(400, 600, 250)
        circuits <= 24 -> Triple(600, 800, 250)
        circuits <= 36 -> Triple(800, 1000, 300)
        circuits <= 48 -> Triple(1000, 1200, 300)
        else -> Triple(1200, 1600, 400)
    }

    val model = when (panelType) {
        "Ana Dağıtım Panosu" -> "ADP-${mainBreaker}A"
        "Alt Dağıtım Panosu" -> "AltDP-${mainBreaker}A"
        "Kompanzasyon Panosu" -> "KP-${mainBreaker}A"
        else -> "DP-${mainBreaker}A"
    }

    val recommendations = mutableListOf<String>()
    if (circuits > 36) recommendations.add("Modüler pano kullanımı önerilir")
    if (current > 400) recommendations.add("Bara sistemi bakırlı olmalıdır")
    if (panelType == "Ana Dağıtım Panosu") recommendations.add("Yangın algılama sistemi eklenmelidir")

    return PanelResult(
        width, height, depth, model, mainBreaker, busbar,
        ipRating = if (panelType.contains("Dış")) "IP65" else "IP54",
        recommendations = recommendations
    )
}

