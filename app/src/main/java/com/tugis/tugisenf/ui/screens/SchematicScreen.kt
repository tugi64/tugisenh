package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchematicScreen() {
    var showTransformer by remember { mutableStateOf(true) }
    var showMainBreaker by remember { mutableStateOf(true) }
    var showDistribution by remember { mutableStateOf(true) }
    var showLoads by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tek Hat Şeması") },
                actions = {
                    IconButton(onClick = { /* Save schematic */ }) {
                        Icon(Icons.Default.Save, contentDescription = "Kaydet")
                    }
                    IconButton(onClick = { /* Export schematic */ }) {
                        Icon(Icons.Default.Download, contentDescription = "İndir")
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
            // Control Panel
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Şema Elemanları", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        FilterChip(
                            selected = showTransformer,
                            onClick = { showTransformer = !showTransformer },
                            label = { Text("Trafo") },
                            leadingIcon = { Icon(Icons.Default.Transform, null) }
                        )
                        FilterChip(
                            selected = showMainBreaker,
                            onClick = { showMainBreaker = !showMainBreaker },
                            label = { Text("Ana Şalter") },
                            leadingIcon = { Icon(Icons.Default.PowerOff, null) }
                        )
                        FilterChip(
                            selected = showDistribution,
                            onClick = { showDistribution = !showDistribution },
                            label = { Text("Dağıtım") },
                            leadingIcon = { Icon(Icons.Default.Dashboard, null) }
                        )
                        FilterChip(
                            selected = showLoads,
                            onClick = { showLoads = !showLoads },
                            label = { Text("Yükler") },
                            leadingIcon = { Icon(Icons.Default.Lightbulb, null) }
                        )
                    }
                }
            }

            // Schematic Drawing
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val width = size.width
                        val height = size.height
                        val centerX = width / 2

                        val lineColor = Color.Black
                        val strokeWidth = 3f

                        // Draw power lines (vertical main line)
                        drawLine(
                            color = lineColor,
                            start = Offset(centerX, 50f),
                            end = Offset(centerX, height - 50f),
                            strokeWidth = strokeWidth
                        )

                        var yPosition = 100f

                        // Transformer
                        if (showTransformer) {
                            drawCircle(
                                color = lineColor,
                                radius = 40f,
                                center = Offset(centerX, yPosition),
                                style = Stroke(width = strokeWidth)
                            )
                            // Transformer symbol
                            drawLine(
                                color = lineColor,
                                start = Offset(centerX - 20, yPosition),
                                end = Offset(centerX + 20, yPosition),
                                strokeWidth = strokeWidth
                            )
                            yPosition += 100f
                        }

                        // Main Breaker
                        if (showMainBreaker) {
                            val breakerSize = 30f
                            drawRect(
                                color = lineColor,
                                topLeft = Offset(centerX - breakerSize/2, yPosition - breakerSize/2),
                                size = androidx.compose.ui.geometry.Size(breakerSize, breakerSize),
                                style = Stroke(width = strokeWidth)
                            )
                            // Breaker contacts
                            drawLine(
                                color = lineColor,
                                start = Offset(centerX - 10, yPosition + 15),
                                end = Offset(centerX + 10, yPosition + 15),
                                strokeWidth = strokeWidth
                            )
                            yPosition += 100f
                        }

                        // Distribution Panel
                        if (showDistribution) {
                            val panelWidth = 80f
                            val panelHeight = 60f
                            drawRect(
                                color = lineColor,
                                topLeft = Offset(centerX - panelWidth/2, yPosition - panelHeight/2),
                                size = androidx.compose.ui.geometry.Size(panelWidth, panelHeight),
                                style = Stroke(width = strokeWidth)
                            )
                            yPosition += 100f
                        }

                        // Loads
                        if (showLoads) {
                            val loadPositions = listOf(
                                centerX - 150f,
                                centerX,
                                centerX + 150f
                            )

                            loadPositions.forEach { xPos ->
                                // Branch line
                                drawLine(
                                    color = lineColor,
                                    start = Offset(centerX, yPosition),
                                    end = Offset(xPos, yPosition + 50),
                                    strokeWidth = strokeWidth
                                )

                                // Load symbol (circle)
                                drawCircle(
                                    color = lineColor,
                                    radius = 25f,
                                    center = Offset(xPos, yPosition + 80),
                                    style = Stroke(width = strokeWidth)
                                )

                                // Load symbol (X inside)
                                drawLine(
                                    color = lineColor,
                                    start = Offset(xPos - 15, yPosition + 65),
                                    end = Offset(xPos + 15, yPosition + 95),
                                    strokeWidth = strokeWidth
                                )
                                drawLine(
                                    color = lineColor,
                                    start = Offset(xPos + 15, yPosition + 65),
                                    end = Offset(xPos - 15, yPosition + 95),
                                    strokeWidth = strokeWidth
                                )
                            }
                        }

                        // Ground symbol
                        val groundY = height - 100f
                        drawLine(
                            color = lineColor,
                            start = Offset(centerX, groundY - 30),
                            end = Offset(centerX, groundY),
                            strokeWidth = strokeWidth
                        )
                        // Ground lines
                        listOf(30f, 20f, 10f).forEachIndexed { index, length ->
                            drawLine(
                                color = lineColor,
                                start = Offset(centerX - length, groundY + index * 8),
                                end = Offset(centerX + length, groundY + index * 8),
                                strokeWidth = strokeWidth
                            )
                        }
                    }
                }
            }

            // Legend
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Sembol Açıklaması", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("⊙ Trafo | ▢ Şalter | ▭ Pano | ⊗ Yük | ⊥ Topraklama",
                        style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

