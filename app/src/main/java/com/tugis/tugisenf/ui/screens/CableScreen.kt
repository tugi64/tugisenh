package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tugis.tugisenf.data.model.*
import com.tugis.tugisenf.viewmodel.CableViewModel
import java.util.Locale

// Eksik iconlar için top-level vals
private val ThermostatIcon: ImageVector = Icons.Default.Brightness7
private val StraightenIcon: ImageVector = Icons.Default.Straighten

/**
 * Kablo Hesaplama Ekranı
 * B-PRO EDS benzeri kablo kesit hesaplama modülü
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CableScreen(
    viewModel: CableViewModel = viewModel()
) {
    val errorMessage by viewModel.errorMessage.collectAsState(initial = null as String?)
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(errorMessage) {
        errorMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearError()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            var power by remember { mutableStateOf("") }
            var length by remember { mutableStateOf("") }
            var voltage by remember { mutableStateOf("230") }
            var powerFactor by remember { mutableStateOf("0.85") }
            var selectedPhaseType by remember { mutableStateOf(PhaseType.SINGLE_PHASE) }
            var selectedCableType by remember { mutableStateOf(CableType.NYM) }
            var selectedInstallation by remember { mutableStateOf(InstallationType.IN_CONDUIT) }
            var ambientTemp by remember { mutableStateOf("30") }

            var showPhaseMenu by remember { mutableStateOf(false) }
            var showCableMenu by remember { mutableStateOf(false) }
            var showInstallationMenu by remember { mutableStateOf(false) }

            val calculationResult by viewModel.calculationResult.collectAsState()
            val isCalculating by viewModel.isCalculating.collectAsState()

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = "Kablo Kesit Hesaplama",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Temel Parametreler",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            OutlinedTextField(
                                value = power,
                                onValueChange = { power = it },
                                label = { Text("Güç (W)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.fillMaxWidth(),
                                leadingIcon = { Icon(Icons.Default.Power, contentDescription = null) }
                            )

                            OutlinedTextField(
                                value = length,
                                onValueChange = { length = it },
                                label = { Text("Kablo Uzunluğu (m)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.fillMaxWidth(),
                                leadingIcon = { Icon(StraightenIcon, contentDescription = null) }
                            )

                            OutlinedTextField(
                                value = voltage,
                                onValueChange = { voltage = it },
                                label = { Text("Gerilim (V)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.fillMaxWidth(),
                                leadingIcon = { Icon(Icons.Default.ElectricBolt, contentDescription = null) }
                            )

                            OutlinedTextField(
                                value = powerFactor,
                                onValueChange = { powerFactor = it },
                                label = { Text("Güç Faktörü (cos φ)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.fillMaxWidth(),
                                supportingText = { Text("0.0 - 1.0 arası") }
                            )
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Kablo Özellikleri",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            // Faz Tipi Seçimi
                            ExposedDropdownMenuBox(
                                expanded = showPhaseMenu,
                                onExpandedChange = { showPhaseMenu = it }
                            ) {
                                OutlinedTextField(
                                    value = selectedPhaseType.displayName,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Faz Tipi") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showPhaseMenu) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .menuAnchor()
                                )
                                ExposedDropdownMenu(
                                    expanded = showPhaseMenu,
                                    onDismissRequest = { showPhaseMenu = false }
                                ) {
                                    PhaseType.entries.forEach { phase ->
                                        DropdownMenuItem(
                                            text = { Text(phase.displayName) },
                                            onClick = {
                                                selectedPhaseType = phase
                                                voltage = if (phase == PhaseType.SINGLE_PHASE) "230" else "400"
                                                showPhaseMenu = false
                                            }
                                        )
                                    }
                                }
                            }

                            // Kablo Tipi Seçimi
                            ExposedDropdownMenuBox(
                                expanded = showCableMenu,
                                onExpandedChange = { showCableMenu = it }
                            ) {
                                OutlinedTextField(
                                    value = selectedCableType.displayName,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Kablo Tipi") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCableMenu) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .menuAnchor()
                                )
                                ExposedDropdownMenu(
                                    expanded = showCableMenu,
                                    onDismissRequest = { showCableMenu = false }
                                ) {
                                    CableType.entries.forEach { cable ->
                                        DropdownMenuItem(
                                            text = { Text(cable.displayName) },
                                            onClick = {
                                                selectedCableType = cable
                                                showCableMenu = false
                                            }
                                        )
                                    }
                                }
                            }

                            // Montaj Şekli Seçimi
                            ExposedDropdownMenuBox(
                                expanded = showInstallationMenu,
                                onExpandedChange = { showInstallationMenu = it }
                            ) {
                                OutlinedTextField(
                                    value = selectedInstallation.displayName,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("Montaj Şekli") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showInstallationMenu) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .menuAnchor()
                                )
                                ExposedDropdownMenu(
                                    expanded = showInstallationMenu,
                                    onDismissRequest = { showInstallationMenu = false }
                                ) {
                                    InstallationType.entries.forEach { installation ->
                                        DropdownMenuItem(
                                            text = { Text(installation.displayName) },
                                            onClick = {
                                                selectedInstallation = installation
                                                showInstallationMenu = false
                                            }
                                        )
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = ambientTemp,
                                onValueChange = { ambientTemp = it },
                                label = { Text("Ortam Sıcaklığı (°C)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                modifier = Modifier.fillMaxWidth(),
                                leadingIcon = { Icon(ThermostatIcon, contentDescription = null) }
                            )
                        }
                    }
                }

                item {
                    Button(
                        onClick = {
                            val p = power.toDoubleOrNull() ?: 0.0
                            val l = length.toDoubleOrNull() ?: 0.0
                            val v = voltage.toDoubleOrNull() ?: 230.0
                            val pf = powerFactor.toDoubleOrNull() ?: 0.85
                            val temp = ambientTemp.toDoubleOrNull() ?: 30.0

                            if (p > 0 && l > 0 && v > 0 && pf > 0 && pf <= 1) {
                                viewModel.calculateCable(
                                    power = p,
                                    length = l,
                                    voltage = v,
                                    powerFactor = pf,
                                    phaseType = selectedPhaseType,
                                    cableType = selectedCableType,
                                    installationType = selectedInstallation,
                                    ambientTemp = temp
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        enabled = !isCalculating
                    ) {
                        if (isCalculating) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Icon(Icons.Default.Calculate, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("HESAPLA", style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }

                calculationResult?.let { result ->
                    item {
                        CableResultCard(result, onSave = { viewModel.saveLastCalculation() })
                    }
                }
            }
        }
    }
}

@Composable
fun CableResultCard(result: CableCalculationResult, onSave: () -> Unit = {}) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (result.isAcceptable)
                MaterialTheme.colorScheme.tertiaryContainer
            else
                MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Hesaplama Sonucu",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = if (result.isAcceptable) Icons.Default.CheckCircle else Icons.Default.Warning,
                    contentDescription = null,
                    tint = if (result.isAcceptable)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.error
                )
            }

            HorizontalDivider()

            ResultRow("Önerilen Kesit", result.recommendedCrossSection.displayText, true)
            ResultRow("Gerilim Düşümü", String.format(Locale.getDefault(), "%.2f V (%.2f%%)",
                result.voltageDrop, result.voltageDropPercentage))
            ResultRow("Maksimum Akım", String.format(Locale.getDefault(), "%.2f A", result.maxCurrent))
            ResultRow("Güç Kaybı", String.format(Locale.getDefault(), "%.2f W", result.powerLoss))

            if (result.warnings.isNotEmpty()) {
                HorizontalDivider()
                Text(
                    text = "Uyarılar:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.error
                )
                result.warnings.forEach { warning ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = warning,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }

            if (result.details.isNotEmpty()) {
                HorizontalDivider()
                Text(
                    text = "Detaylar:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                result.details.forEach { (key, value) ->
                    ResultRow(key, value, false)
                }
            }

            // Save button
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onSave) {
                    Text("KAYDET")
                }
            }
        }
    }
}

@Composable
fun ResultRow(label: String, value: String, highlight: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = if (highlight) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            fontWeight = if (highlight) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = value,
            style = if (highlight) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
            fontWeight = if (highlight) FontWeight.Bold else FontWeight.Normal,
            color = if (highlight) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    }
}
