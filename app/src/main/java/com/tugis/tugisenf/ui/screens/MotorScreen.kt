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
import com.tugis.tugisenf.viewmodel.MotorViewModel
import com.tugis.tugisenf.data.model.MotorParameters
import com.tugis.tugisenf.data.model.MotorStartingMethod
import com.tugis.tugisenf.data.model.MotorServiceType
import com.tugis.tugisenf.data.model.PowerCalculationResult

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MotorScreen(
    viewModel: MotorViewModel = viewModel()
) {
    var power by remember { mutableStateOf("1.0") }
    var voltage by remember { mutableStateOf("400") }
    var powerFactor by remember { mutableStateOf("0.85") }
    var efficiency by remember { mutableStateOf("0.9") }
    var starting by remember { mutableStateOf(MotorStartingMethod.DIRECT_ON_LINE) }
    var service by remember { mutableStateOf(MotorServiceType.CONTINUOUS) }

    val result by viewModel.calculationResult.collectAsState()
    val isCalculating by viewModel.isCalculating.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(error) {
        error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(hostState = snackbarHostState) }) { padding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(padding), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Motor Hesaplamaları", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            OutlinedTextField(value = power, onValueChange = { power = it }, label = { Text("Güç (kW)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = voltage, onValueChange = { voltage = it }, label = { Text("Gerilim (V)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = powerFactor, onValueChange = { powerFactor = it }, label = { Text("Güç Faktörü (cos φ)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = efficiency, onValueChange = { efficiency = it }, label = { Text("Verim") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())

            Button(onClick = {
                val p = power.toDoubleOrNull() ?: 0.0
                val v = voltage.toDoubleOrNull() ?: 400.0
                val pf = powerFactor.toDoubleOrNull() ?: 0.85
                val eff = efficiency.toDoubleOrNull() ?: 1.0
                val params = MotorParameters(power = p, voltage = v, powerFactor = pf, efficiency = eff, startingMethod = starting, serviceType = service)
                viewModel.calculateMotor(params)
            }, modifier = Modifier.fillMaxWidth(), enabled = !isCalculating) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Aktif Güç: ${"%.2f".format(r.activePower)} W")
                        Text("Akım: ${"%.2f".format(r.current)} A")
                    }
                }
            }
        }
    }
}
