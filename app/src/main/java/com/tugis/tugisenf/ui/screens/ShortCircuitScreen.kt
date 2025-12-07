package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tugis.tugisenf.viewmodel.*
import com.tugis.tugisenf.data.model.CableCrossSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShortCircuitScreen(
    viewModel: ShortCircuitViewModel = viewModel()
) {
    var voltage by remember { mutableStateOf("400") }
    var transformerPower by remember { mutableStateOf("630") }
    var transformerImpedance by remember { mutableStateOf("4") }
    var cableLength by remember { mutableStateOf("50") }
    var selectedSection by remember { mutableStateOf(CableCrossSection.STANDARD_SECTIONS[10]) }

    val result by viewModel.calculationResult.collectAsState()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Kısa Devre Hesabı",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = voltage,
                onValueChange = { voltage = it },
                label = { Text("Sistem Gerilimi (V)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = transformerPower,
                onValueChange = { transformerPower = it },
                label = { Text("Trafo Gücü (kVA)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = transformerImpedance,
                onValueChange = { transformerImpedance = it },
                label = { Text("Trafo Empedansı (%)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = cableLength,
                onValueChange = { cableLength = it },
                label = { Text("Kablo Uzunluğu (m)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    viewModel.calculate(
                        voltage.toDoubleOrNull() ?: 400.0,
                        transformerPower.toDoubleOrNull() ?: 630.0,
                        transformerImpedance.toDoubleOrNull() ?: 4.0,
                        cableLength.toDoubleOrNull() ?: 50.0,
                        selectedSection
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Kısa Devre Akımı: ${"%.2f".format(r.shortCircuitCurrent)} kA", fontWeight = FontWeight.Bold)
                        Text("Tepe Akımı: ${"%.2f".format(r.peakCurrent)} kA")
                        Text("Termal Stres: ${"%.2f".format(r.thermalStress)} kA²s")
                        Text("Minimum Şalter: ${"%.2f".format(r.minimumBreakerRating)} kA")
                        Text("Kesme Kapasitesi: ${"%.2f".format(r.breakingCapacity)} kA")

                        if (r.warnings.isNotEmpty()) {
                            HorizontalDivider()
                            Text("Uyarılar:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                            r.warnings.forEach { warning ->
                                Text("• $warning", color = MaterialTheme.colorScheme.error)
                            }
                        }
                    }
                }
            }
        }
    }
}

