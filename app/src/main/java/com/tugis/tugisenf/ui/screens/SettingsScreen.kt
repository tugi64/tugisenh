package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tugis.tugisenf.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: SettingsViewModel = viewModel()) {
    val defaultVoltage by viewModel.defaultVoltage.collectAsState()
    val defaultPowerFactor by viewModel.defaultPowerFactor.collectAsState()
    val defaultTemperature by viewModel.defaultTemperature.collectAsState()
    val maxVoltageDrop by viewModel.maxVoltageDrop.collectAsState()
    val defaultCurrency by viewModel.defaultCurrency.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Ayarlar") })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Text(
                    "Varsayılan Değerler",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                SettingSlider(
                    title = "Sistem Gerilimi",
                    value = defaultVoltage.toFloat(),
                    valueRange = 230f..400f,
                    onValueChange = { viewModel.setDefaultVoltage(it.toDouble()) },
                    valueText = "${defaultVoltage.toInt()} V"
                )
            }

            item {
                SettingSlider(
                    title = "Güç Faktörü (cos φ)",
                    value = defaultPowerFactor.toFloat(),
                    valueRange = 0.6f..1.0f,
                    onValueChange = { viewModel.setDefaultPowerFactor(it.toDouble()) },
                    valueText = "%.2f".format(defaultPowerFactor)
                )
            }

            item {
                SettingSlider(
                    title = "Ortam Sıcaklığı",
                    value = defaultTemperature.toFloat(),
                    valueRange = 20f..50f,
                    onValueChange = { viewModel.setDefaultTemperature(it.toDouble()) },
                    valueText = "${defaultTemperature.toInt()} °C"
                )
            }

            item {
                SettingSlider(
                    title = "Max Gerilim Düşümü",
                    value = maxVoltageDrop.toFloat(),
                    valueRange = 1f..5f,
                    onValueChange = { viewModel.setMaxVoltageDrop(it.toDouble()) },
                    valueText = "%.1f %%".format(maxVoltageDrop)
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Genel Ayarlar",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                var expanded by remember { mutableStateOf(false) }
                val currencies = listOf("TRY", "USD", "EUR")

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = it }
                ) {
                    OutlinedTextField(
                        value = defaultCurrency,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Para Birimi") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        currencies.forEach { currency ->
                            DropdownMenuItem(
                                text = { Text(currency) },
                                onClick = {
                                    viewModel.setDefaultCurrency(currency)
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    "Uygulama",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    ListItem(
                        headlineContent = { Text("Sürüm") },
                        supportingContent = { Text("1.0.0 (Beta)") },
                        leadingContent = { Icon(Icons.Default.Info, contentDescription = null) }
                    )
                }
            }

            item {
                Card(modifier = Modifier.fillMaxWidth()) {
                    ListItem(
                        headlineContent = { Text("Geliştirici") },
                        supportingContent = { Text("TUGİS ENH") },
                        leadingContent = { Icon(Icons.Default.Code, contentDescription = null) }
                    )
                }
            }

            item {
                Button(
                    onClick = { viewModel.resetToDefaults() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(Icons.Default.Restore, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Varsayılanlara Sıfırla")
                }
            }
        }
    }
}

@Composable
fun SettingSlider(
    title: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
    valueText: String
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(valueText, fontWeight = FontWeight.Bold)
            }
            Slider(
                value = value,
                onValueChange = onValueChange,
                valueRange = valueRange
            )
        }
    }
}

