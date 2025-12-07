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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tugis.tugisenf.data.repository.MaterialCatalog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialsScreen() {
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf(
        "Kablolar" to Icons.Default.Cable,
        "Sigortalar" to Icons.Default.PowerOff,
        "Motorlar" to Icons.Default.Settings,
        "Kondansatör" to Icons.Default.BatteryChargingFull,
        "Trafolar" to Icons.Default.Transform,
        "Aydınlatma" to Icons.Default.Lightbulb,
        "Kaçak Akım" to Icons.Default.Shield
    )

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Text(
                "Malzeme Katalogları",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            ScrollableTabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, (title, icon) ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) },
                        icon = { Icon(icon, contentDescription = null) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                when (selectedTab) {
                    0 -> items(MaterialCatalog.CABLES) { cable ->
                        CableCard(cable)
                    }
                    1 -> items(MaterialCatalog.BREAKERS) { breaker ->
                        BreakerCard(breaker)
                    }
                    2 -> items(MaterialCatalog.MOTORS) { motor ->
                        MotorCard(motor)
                    }
                    3 -> items(MaterialCatalog.CAPACITORS) { capacitor ->
                        CapacitorCard(capacitor)
                    }
                    4 -> items(MaterialCatalog.TRANSFORMERS) { transformer ->
                        TransformerCard(transformer)
                    }
                    5 -> items(MaterialCatalog.LUMINAIRES) { luminaire ->
                        LuminaireCard(luminaire)
                    }
                    6 -> items(MaterialCatalog.RCDS) { rcd ->
                        RCDCard(rcd)
                    }
                }
            }
        }
    }
}

@Composable
fun CableCard(cable: MaterialCatalog.CableSpec) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(cable.code, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${cable.type} ${cable.cores}x${cable.section} mm²", style = MaterialTheme.typography.bodyMedium)
                Text("Max Akım: ${cable.maxCurrent} A", style = MaterialTheme.typography.bodySmall)
                Text(cable.brand, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Icon(Icons.Default.Cable, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun BreakerCard(breaker: MaterialCatalog.BreakerSpec) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(breaker.model, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${breaker.type} ${breaker.ratedCurrent.toInt()}A ${breaker.poles}P", style = MaterialTheme.typography.bodyMedium)
                Text("Kesme: ${breaker.breakingCapacity} kA", style = MaterialTheme.typography.bodySmall)
                Text(breaker.brand, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Icon(Icons.Default.PowerOff, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun MotorCard(motor: MaterialCatalog.MotorSpec) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(motor.model, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${motor.power} kW | ${motor.voltage}V | ${motor.rpm} rpm", style = MaterialTheme.typography.bodyMedium)
                Text("Akım: ${motor.current} A", style = MaterialTheme.typography.bodySmall)
                Text(motor.brand, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Icon(Icons.Default.Settings, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun CapacitorCard(capacitor: MaterialCatalog.CapacitorSpec) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(capacitor.model, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${capacitor.power} kVAR | ${capacitor.voltage}V", style = MaterialTheme.typography.bodyMedium)
                Text("Tip: ${capacitor.type}", style = MaterialTheme.typography.bodySmall)
                Text(capacitor.brand, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Icon(Icons.Default.BatteryChargingFull, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun TransformerCard(transformer: MaterialCatalog.TransformerSpec) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(transformer.model, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${transformer.power.toInt()} kVA | ${transformer.primaryVoltage}V/${transformer.secondaryVoltage}V", style = MaterialTheme.typography.bodyMedium)
                Text("Bağlantı: ${transformer.connectionType}", style = MaterialTheme.typography.bodySmall)
                Text(transformer.brand, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Icon(Icons.Default.Transform, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun LuminaireCard(luminaire: MaterialCatalog.LuminaireSpec) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(luminaire.model, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${luminaire.type} ${luminaire.power.toInt()}W | ${luminaire.flux.toInt()} lm", style = MaterialTheme.typography.bodyMedium)
                Text("${luminaire.colorTemp}K", style = MaterialTheme.typography.bodySmall)
                Text(luminaire.brand, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Icon(Icons.Default.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun RCDCard(rcd: MaterialCatalog.RCDSpec) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(rcd.model, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text("${rcd.ratedCurrent.toInt()}A | ${rcd.sensitivity}mA | ${rcd.poles}P", style = MaterialTheme.typography.bodyMedium)
                Text("Tip: ${rcd.type}", style = MaterialTheme.typography.bodySmall)
                Text(rcd.brand, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            Icon(Icons.Default.Shield, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

