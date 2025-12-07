package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tugis.tugisenf.viewmodel.HistoryViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(viewModel: HistoryViewModel = viewModel()) {
    val context = LocalContext.current
    val calculations by viewModel.calculations.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf("Tümü") }

    val filterOptions = listOf("Tümü", "Kablo", "Güç", "Motor", "Kompanzasyon", "Kısa Devre", "Aydınlatma", "Trafo", "Topraklama")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hesaplama Geçmişi") },
                actions = {
                    IconButton(onClick = {
                        viewModel.exportToExcel(context)
                    }) {
                        Icon(Icons.Default.Download, contentDescription = "Excel İndir")
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Tümünü Sil")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Filter Chips
            ScrollableTabRow(
                selectedTabIndex = filterOptions.indexOf(selectedFilter),
                modifier = Modifier.fillMaxWidth()
            ) {
                filterOptions.forEach { filter ->
                    Tab(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        text = { Text(filter) }
                    )
                }
            }

            // Calculations List
            if (calculations.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.History,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "Henüz kayıtlı hesaplama yok",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                val filteredCalculations = if (selectedFilter == "Tümü") {
                    calculations
                } else {
                    calculations.filter { it.calculationType.contains(selectedFilter, ignoreCase = true) }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredCalculations) { calculation ->
                        CalculationHistoryCard(
                            calculation = calculation,
                            onExportPdf = { viewModel.exportToPdf(context, it) },
                            onDelete = { viewModel.deleteCalculation(it) },
                            onToggleFavorite = { viewModel.toggleFavorite(it) }
                        )
                    }
                }
            }
        }

        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                title = { Text("Tümünü Sil") },
                text = { Text("Tüm hesaplama geçmişini silmek istediğinize emin misiniz?") },
                confirmButton = {
                    Button(onClick = {
                        viewModel.deleteAllCalculations()
                        showDeleteDialog = false
                    }) {
                        Text("Sil")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteDialog = false }) {
                        Text("İptal")
                    }
                }
            )
        }
    }
}

@Composable
fun CalculationHistoryCard(
    calculation: com.tugis.tugisenf.data.local.CalculationEntity,
    onExportPdf: (com.tugis.tugisenf.data.local.CalculationEntity) -> Unit,
    onDelete: (com.tugis.tugisenf.data.local.CalculationEntity) -> Unit,
    onToggleFavorite: (com.tugis.tugisenf.data.local.CalculationEntity) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (calculation.isFavorite)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        calculation.calculationType,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    if (calculation.projectName.isNotEmpty()) {
                        Text(
                            "Proje: ${calculation.projectName}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Text(
                        SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
                            .format(Date(calculation.timestamp)),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row {
                    IconButton(onClick = { onToggleFavorite(calculation) }) {
                        Icon(
                            if (calculation.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = "Favori",
                            tint = if (calculation.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onExportPdf(calculation) }) {
                        Icon(Icons.Default.PictureAsPdf, contentDescription = "PDF")
                    }
                    IconButton(onClick = { onDelete(calculation) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Sil")
                    }
                }
            }

            if (calculation.description.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    calculation.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

