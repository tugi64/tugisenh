package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tugis.tugisenf.viewmodel.CompensationViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompensationScreen(
    viewModel: CompensationViewModel = viewModel()
) {
    var activePower by remember { mutableStateOf(0.0) }
    var currentPF by remember { mutableStateOf(0.85) }
    var targetPF by remember { mutableStateOf(0.95) }

    val result by viewModel.calculationResult.collectAsState()
    val isCalculating by viewModel.isCalculating.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(error) {
        error?.let { snackbarHostState.showSnackbar(it); viewModel.clearError() }
    }

    Scaffold { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(16.dp).padding(padding), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Kompanzasyon", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            // Keep simple: no explicit KeyboardOptions to avoid compatibility issues
            OutlinedTextField(value = activePower.toString(), onValueChange = { activePower = it.toDoubleOrNull() ?: 0.0 }, label = { Text("Aktif Güç (kW)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = currentPF.toString(), onValueChange = { currentPF = it.toDoubleOrNull() ?: 0.0 }, label = { Text("Mevcut cos φ") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = targetPF.toString(), onValueChange = { targetPF = it.toDoubleOrNull() ?: 0.0 }, label = { Text("Hedef cos φ") }, modifier = Modifier.fillMaxWidth())

            Button(onClick = { viewModel.calculateCompensation(activePower, currentPF, targetPF) }, modifier = Modifier.fillMaxWidth(), enabled = !isCalculating) {
                Text("HESAPLA")
            }

            result?.let { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Gerekli Kapasite: ${"%.2f".format(r.requiredCapacitance)} kVAR")
                        Text("Enerji Tasarrufu: ${"%.2f".format(r.energySaving)} %")
                    }
                }
            }
        }
    }
}
