package com.tugis.tugisenf.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.tugis.tugisenf.data.local.ProjectEntity
import com.tugis.tugisenf.viewmodel.ProjectViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectsScreen(viewModel: ProjectViewModel = viewModel()) {
    val projects by viewModel.projects.collectAsState()
    var showCreateDialog by remember { mutableStateOf(false) }
    var editingProject by remember { mutableStateOf<ProjectEntity?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Proje Yönetimi") },
                actions = {
                    IconButton(onClick = { showCreateDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = "Yeni Proje")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showCreateDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Yeni Proje")
            }
        }
    ) { padding ->
        if (projects.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.Folder,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "Henüz proje yok",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { showCreateDialog = true }) {
                        Text("İlk Projeyi Oluştur")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(projects) { project ->
                    ProjectCard(
                        project = project,
                        onEdit = { editingProject = it },
                        onDelete = { viewModel.deleteProject(it) }
                    )
                }
            }
        }

        if (showCreateDialog) {
            ProjectDialog(
                project = null,
                onDismiss = { showCreateDialog = false },
                onSave = { project ->
                    viewModel.saveProject(project)
                    showCreateDialog = false
                }
            )
        }

        editingProject?.let { project ->
            ProjectDialog(
                project = project,
                onDismiss = { editingProject = null },
                onSave = { updatedProject ->
                    viewModel.updateProject(updatedProject)
                    editingProject = null
                }
            )
        }
    }
}

@Composable
fun ProjectCard(
    project: ProjectEntity,
    onEdit: (ProjectEntity) -> Unit,
    onDelete: (ProjectEntity) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        project.projectName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    if (project.projectCode.isNotEmpty()) {
                        Text(
                            "Kod: ${project.projectCode}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
                Row {
                    IconButton(onClick = { onEdit(project) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Düzenle")
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Sil")
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (project.client.isNotEmpty()) {
                Row {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Müşteri: ${project.client}", style = MaterialTheme.typography.bodyMedium)
                }
            }

            if (project.location.isNotEmpty()) {
                Row {
                    Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Konum: ${project.location}", style = MaterialTheme.typography.bodyMedium)
                }
            }

            if (project.engineer.isNotEmpty()) {
                Row {
                    Icon(Icons.Default.Engineering, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Mühendis: ${project.engineer}", style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Oluşturulma: ${SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date(project.createdDate))}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (project.description.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    project.description,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Projeyi Sil") },
            text = { Text("${project.projectName} projesini silmek istediğinize emin misiniz?") },
            confirmButton = {
                Button(onClick = {
                    onDelete(project)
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectDialog(
    project: ProjectEntity?,
    onDismiss: () -> Unit,
    onSave: (ProjectEntity) -> Unit
) {
    var projectName by remember { mutableStateOf(project?.projectName ?: "") }
    var projectCode by remember { mutableStateOf(project?.projectCode ?: "") }
    var client by remember { mutableStateOf(project?.client ?: "") }
    var location by remember { mutableStateOf(project?.location ?: "") }
    var engineer by remember { mutableStateOf(project?.engineer ?: "") }
    var description by remember { mutableStateOf(project?.description ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (project == null) "Yeni Proje" else "Projeyi Düzenle") },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = projectName,
                    onValueChange = { projectName = it },
                    label = { Text("Proje Adı *") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = projectCode,
                    onValueChange = { projectCode = it },
                    label = { Text("Proje Kodu") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = client,
                    onValueChange = { client = it },
                    label = { Text("Müşteri") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text("Konum") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = engineer,
                    onValueChange = { engineer = it },
                    label = { Text("Mühendis") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Açıklama") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (projectName.isNotEmpty()) {
                        val newProject = ProjectEntity(
                            id = project?.id ?: 0,
                            projectName = projectName,
                            projectCode = projectCode,
                            client = client,
                            location = location,
                            engineer = engineer,
                            description = description,
                            createdDate = project?.createdDate ?: System.currentTimeMillis(),
                            lastModified = System.currentTimeMillis()
                        )
                        onSave(newProject)
                    }
                },
                enabled = projectName.isNotEmpty()
            ) {
                Text("Kaydet")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("İptal")
            }
        }
    )
}

