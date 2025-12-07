package com.tugis.tugisenf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.tugis.tugisenf.ui.screens.*

/**
 * tugisENH - Ana Aktivite
 * Elektrik hesaplama programının ana ekranı
 * B-PRO EDS benzeri tam özellikli elektrik tasarım programı
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    var selectedModule by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "tugisENH - Elektrik Tasarım Programı",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                navigationIcon = {
                    if (selectedModule != null) {
                        IconButton(onClick = { selectedModule = null }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Geri")
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { selectedTab = 4 }) {
                        Icon(Icons.Default.Settings, contentDescription = "Ayarlar")
                    }
                }
            )
        },
        bottomBar = {
            if (selectedModule == null) {
                NavigationBar {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Calculate, contentDescription = null) },
                        label = { Text("Hesaplamalar") },
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Link, contentDescription = null) },
                        label = { Text("Kablo") },
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Power, contentDescription = null) },
                        label = { Text("Güç") },
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.ListAlt, contentDescription = null) },
                        label = { Text("Malzeme") },
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.History, contentDescription = null) },
                        label = { Text("Geçmiş") },
                        selected = selectedTab == 4,
                        onClick = { selectedTab = 4 }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Folder, contentDescription = null) },
                        label = { Text("Projeler") },
                        selected = selectedTab == 5,
                        onClick = { selectedTab = 5 }
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (selectedModule != null) {
                // Navigate to selected calculation module
                when (selectedModule) {
                    "Ohm Kanunu" -> OhmLawScreen()
                    "Güç Hesaplamaları" -> PowerScreen()
                    "Kablo Kesit Hesabı" -> CableScreen()
                    "Motor Hesaplamaları" -> MotorScreen()
                    "Kompanzasyon" -> CompensationScreen()
                    "Kısa Devre Hesabı" -> ShortCircuitScreen()
                    "Gerilim Düşümü" -> VoltageDropScreen()
                    "Aydınlatma Hesabı" -> LightingScreen()
                    "Trafo Hesaplamaları" -> TransformerDetailedScreen()
                    "Topraklama" -> GroundingScreen()
                    "Pano Hesaplamaları" -> PanelCalculationScreen()
                    "Tek Hat Şeması" -> SchematicScreen()
                    else -> {
                        // Placeholder for other modules
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$selectedModule\n(Yakında eklenecek)",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            } else {
                when (selectedTab) {
                    0 -> CalculationsScreen(onModuleClick = { moduleName -> selectedModule = moduleName })
                    1 -> CableScreen()
                    2 -> PowerScreen()
                    3 -> MaterialsScreen()
                    4 -> HistoryScreen()
                    5 -> ProjectsScreen()
                }
            }
        }
    }
}
