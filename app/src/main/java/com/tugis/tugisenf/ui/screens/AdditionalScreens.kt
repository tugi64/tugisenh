package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tugis.tugisenf.viewmodel.LightingViewModel
import com.tugis.tugisenf.data.model.LightingParameters

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LightingScreen(viewModel: LightingViewModel = viewModel()) {
    var roomLength by remember { mutableStateOf("10") }
    var roomWidth by remember { mutableStateOf("8") }
    var roomHeight by remember { mutableStateOf("3") }
    var requiredIlluminance by remember { mutableStateOf("500") }
    var luminaireFlux by remember { mutableStateOf("3600") }

    val result by viewModel.calculationResult.collectAsState()

    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).padding(padding),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Aydınlatma Hesabı", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            OutlinedTextField(value = roomLength, onValueChange = { roomLength = it }, label = { Text("Oda Uzunluğu (m)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = roomWidth, onValueChange = { roomWidth = it }, label = { Text("Oda Genişliği (m)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = roomHeight, onValueChange = { roomHeight = it }, label = { Text("Tavan Yüksekliği (m)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = requiredIlluminance, onValueChange = { requiredIlluminance = it }, label = { Text("Gerekli Aydınlatma (lux)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = luminaireFlux, onValueChange = { luminaireFlux = it }, label = { Text("Armatür Akısı (lumen)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())

            Button(onClick = {
                val params = LightingParameters(
                    roomLength = roomLength.toDoubleOrNull() ?: 10.0,
                    roomWidth = roomWidth.toDoubleOrNull() ?: 8.0,
                    roomHeight = roomHeight.toDoubleOrNull() ?: 3.0,
                    requiredIlluminance = requiredIlluminance.toDoubleOrNull() ?: 500.0,
                    luminaireFlux = luminaireFlux.toDoubleOrNull() ?: 3600.0
                )
                viewModel.calculate(params)
            }, modifier = Modifier.fillMaxWidth()) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Armatür Sayısı: ${r.numberOfLuminaires} adet", fontWeight = FontWeight.Bold)
                        Text("Gerçek Aydınlatma: ${"%.2f".format(r.actualIlluminance)} lux")
                        Text("Armatür Aralığı: ${"%.2f".format(r.luminaireSpacing)} m")
                        Text("Toplam Güç: ${"%.2f".format(r.totalPower)} W")
                        Text("Güç Yoğunluğu: ${"%.2f".format(r.powerDensity)} W/m²")
                        Text("Yerleşim: ${r.layout}")
                    }
                }
            }
        }
    }
}

@Composable
fun VoltageDropScreen() {
    Scaffold { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text("Gerilim Düşümü Hesabı\n(Kablo ekranında mevcut)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransformerDetailedScreen(viewModel: com.tugis.tugisenf.viewmodel.TransformerViewModel = viewModel()) {
    var power by remember { mutableStateOf("630") }
    var primaryVoltage by remember { mutableStateOf("31500") }
    var secondaryVoltage by remember { mutableStateOf("400") }
    var impedance by remember { mutableStateOf("4") }

    val result by viewModel.calculationResult.collectAsState()

    Scaffold { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(16.dp).padding(padding), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Trafo Hesaplamaları", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            OutlinedTextField(value = power, onValueChange = { power = it }, label = { Text("Trafo Gücü (kVA)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = primaryVoltage, onValueChange = { primaryVoltage = it }, label = { Text("Primer Gerilim (V)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = secondaryVoltage, onValueChange = { secondaryVoltage = it }, label = { Text("Sekonder Gerilim (V)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = impedance, onValueChange = { impedance = it }, label = { Text("Empedans (%)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())

            Button(onClick = {
                val params = com.tugis.tugisenf.data.model.TransformerParameters(
                    power = power.toDoubleOrNull() ?: 630.0,
                    primaryVoltage = primaryVoltage.toDoubleOrNull() ?: 31500.0,
                    secondaryVoltage = secondaryVoltage.toDoubleOrNull() ?: 400.0,
                    impedance = impedance.toDoubleOrNull() ?: 4.0
                )
                viewModel.calculate(params)
            }, modifier = Modifier.fillMaxWidth()) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Primer Akım: ${"%.2f".format(r.primaryCurrent)} A", fontWeight = FontWeight.Bold)
                        Text("Sekonder Akım: ${"%.2f".format(r.secondaryCurrent)} A", fontWeight = FontWeight.Bold)
                        Text("Boşta Kayıp: ${"%.2f".format(r.noLoadLoss)} kW")
                        Text("Yükte Kayıp: ${"%.2f".format(r.loadLoss)} kW")
                        Text("Verim: ${"%.2f".format(r.efficiency)} %")
                        Text("Gerilim Regülasyonu: ${"%.2f".format(r.voltageRegulation)} %")
                        Text("Kısa Devre Akımı: ${"%.2f".format(r.shortCircuitCurrent)} kA")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroundingScreen(viewModel: com.tugis.tugisenf.viewmodel.GroundingViewModel = viewModel()) {
    var soilResistivity by remember { mutableStateOf("100") }
    var numberOfRods by remember { mutableStateOf("1") }
    var requiredResistance by remember { mutableStateOf("10") }

    val result by viewModel.calculationResult.collectAsState()

    Scaffold { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(16.dp).padding(padding), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Topraklama Hesabı", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            OutlinedTextField(value = soilResistivity, onValueChange = { soilResistivity = it }, label = { Text("Toprak Direnci (Ω·m)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = numberOfRods, onValueChange = { numberOfRods = it }, label = { Text("Çubuk Sayısı") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = requiredResistance, onValueChange = { requiredResistance = it }, label = { Text("Gerekli Direnç (Ω)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())

            Button(onClick = {
                val params = com.tugis.tugisenf.data.model.GroundingParameters(
                    soilResistivity = soilResistivity.toDoubleOrNull() ?: 100.0,
                    numberOfRods = numberOfRods.toIntOrNull() ?: 1,
                    requiredResistance = requiredResistance.toDoubleOrNull() ?: 10.0
                )
                viewModel.calculate(params)
            }, modifier = Modifier.fillMaxWidth()) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = if (r.isAcceptable) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer)) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Toplam Direnç: ${"%.2f".format(r.totalResistance)} Ω", fontWeight = FontWeight.Bold)
                        Text("Durum: ${if (r.isAcceptable) "UYGUN ✓" else "UYGUN DEĞİL ✗"}", fontWeight = FontWeight.Bold)
                        Text("Önerilen Çubuk: ${r.recommendedRods} adet")
                        Text("Dokunma Gerilimi: ${"%.2f".format(r.touchVoltage)} V")
                        Text("Adım Gerilimi: ${"%.2f".format(r.stepVoltage)} V")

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

