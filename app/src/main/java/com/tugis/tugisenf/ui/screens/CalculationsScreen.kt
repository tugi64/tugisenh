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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Eksik iconlar için alias/top-level vals
private val CableIcon: ImageVector = Icons.Default.Link
private val GroundingIcon: ImageVector = Icons.Default.Grain

/**
 * Hesaplamalar Ana Ekranı
 * B-PRO EDS benzeri hesaplama modülleri
 */
@Composable
fun CalculationsScreen(onModuleClick: (String) -> Unit = {}) {
    val calculationModules = remember {
        listOf(
            CalculationModule(
                "Ohm Kanunu",
                "Gerilim, akım ve direnç hesaplamaları",
                Icons.Default.Calculate
            ),
            CalculationModule(
                "Güç Hesaplamaları",
                "Aktif, reaktif ve görünür güç hesapları",
                Icons.Default.Power
            ),
            CalculationModule(
                "Kablo Kesit Hesabı",
                "Akım ve gerilim düşümüne göre kesit seçimi",
                CableIcon
            ),
            CalculationModule(
                "Motor Hesaplamaları",
                "Motor akımı ve güç hesapları",
                Icons.Default.Settings
            ),
            CalculationModule(
                "Kompanzasyon",
                "Reaktif güç kompanzasyonu hesabı",
                Icons.Default.TrendingUp
            ),
            CalculationModule(
                "Gerilim Düşümü",
                "Hat gerilim düşümü hesaplama",
                Icons.Default.ShowChart
            ),
            CalculationModule(
                "Kısa Devre Hesabı",
                "Kısa devre akımı ve şalter seçimi",
                Icons.Default.Warning
            ),
            CalculationModule(
                "Aydınlatma Hesabı",
                "Aydınlatma seviyesi ve armatür hesabı",
                Icons.Default.Lightbulb
            ),
            CalculationModule(
                "Trafo Hesaplamaları",
                "Trafo gücü ve akım hesapları",
                Icons.Default.ElectricBolt
            ),
            CalculationModule(
                "Topraklama",
                "Topraklama direnci hesabı",
                GroundingIcon
            ),
            CalculationModule(
                "Pano Hesaplamaları",
                "Elektrik panosu boyutlandırma",
                Icons.Default.Dashboard
            ),
            CalculationModule(
                "Tek Hat Şeması",
                "Elektrik şeması çizimi",
                Icons.Default.Schema
            )
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Elektrik Hesaplamaları",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        items(calculationModules) { module ->
            CalculationModuleCard(module, onClick = { onModuleClick(module.title) })
        }
    }
}

data class CalculationModule(
    val title: String,
    val description: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculationModuleCard(module: CalculationModule, onClick: () -> Unit = {}) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = module.icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = module.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = module.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "İlerle",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
