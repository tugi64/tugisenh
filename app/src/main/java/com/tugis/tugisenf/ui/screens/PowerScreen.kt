package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tugis.tugisenf.viewmodel.PowerViewModel
import com.tugis.tugisenf.data.model.PhaseType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PowerScreen(
    viewModel: PowerViewModel = viewModel()
) {
    var byPowerMode by remember { mutableStateOf(false) }
    var voltage by remember { mutableStateOf("230") }
    var current by remember { mutableStateOf("") }
    var power by remember { mutableStateOf("") }
    var powerFactor by remember { mutableStateOf("0.85") }
    var phase by remember { mutableStateOf(PhaseType.SINGLE_PHASE) }

    val result by viewModel.calculationResult.collectAsState()
    val isCalculating by viewModel.isCalculating.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(key1 = error) {
        error?.let { snackbarHostState.showSnackbar(it); viewModel.clearError() }
    }

    Scaffold(snackbarHost = { SnackbarHost(hostState = snackbarHostState) }) { padding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(padding), verticalArrangement = Arrangement.spacedBy(12.dp)) {

            Text("Güç Hesaplamaları", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { byPowerMode = false }, colors = ButtonDefaults.buttonColors(containerColor = if (!byPowerMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)) { Icon(Icons.Default.ElectricBolt, null); Spacer(Modifier.width(6.dp)); Text("Akımdan") }
                Button(onClick = { byPowerMode = true }, colors = ButtonDefaults.buttonColors(containerColor = if (byPowerMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)) { Icon(Icons.Default.Power, null); Spacer(Modifier.width(6.dp)); Text("Güçten") }
            }

            OutlinedTextField(
                value = voltage,
                onValueChange = { voltage = it },
                label = { Text("Gerilim (V)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Bolt, contentDescription = null) }
            )

            if (!byPowerMode) {
                OutlinedTextField(
                    value = current,
                    onValueChange = { current = it },
                    label = { Text("Akım (A)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Send, contentDescription = null) }
                )
            } else {
                OutlinedTextField(
                    value = power,
                    onValueChange = { power = it },
                    label = { Text("Güç (W)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Power, contentDescription = null) }
                )
            }

            OutlinedTextField(
                value = powerFactor,
                onValueChange = { powerFactor = it },
                label = { Text("Güç Faktörü (cos φ)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Button(onClick = {
                val v = voltage.toDoubleOrNull() ?: 0.0
                val pf = powerFactor.toDoubleOrNull() ?: 1.0
                if (!byPowerMode) {
                    val i = current.toDoubleOrNull() ?: 0.0
                    viewModel.calculatePower(voltage = v, current = i, powerFactor = pf, phaseType = phase)
                } else {
                    val p = power.toDoubleOrNull() ?: 0.0
                    viewModel.calculateFromPower(power = p, voltage = v, powerFactor = pf, phaseType = phase)
                }
            }, modifier = Modifier.fillMaxWidth(), enabled = !isCalculating) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Aktif Güç: ${"%.2f".format(r.activePower)} W")
                        Text("Görünür Güç: ${"%.2f".format(r.apparentPower)} VA")
                        Text("Reaktif Güç: ${"%.2f".format(r.reactivePower)} VAR")
                        Text("Akım: ${"%.2f".format(r.current)} A")
                    }
                }
            }
        }
    }
}
