package com.tugis.tugisenf.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.tugis.tugisenf.data.local.CalculationEntity
import com.tugis.tugisenf.data.local.ProjectEntity
import com.tugis.tugisenf.data.repository.CalculationRepository
import com.tugis.tugisenf.utils.ExcelExportManager
import com.tugis.tugisenf.utils.PdfExportManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HistoryViewModel : ViewModel() {
    private val _calculations = MutableStateFlow<List<CalculationEntity>>(emptyList())
    val calculations: StateFlow<List<CalculationEntity>> = _calculations

    init {
        // TODO: Load from repository
        loadCalculations()
    }

    private fun loadCalculations() {
        viewModelScope.launch {
            // Simulated data for now
            _calculations.value = emptyList()
        }
    }

    fun exportToPdf(context: Context, calculation: CalculationEntity) {
        viewModelScope.launch {
            try {
                val params = Gson().fromJson<Map<String, String>>(
                    calculation.inputParams,
                    object : com.google.gson.reflect.TypeToken<Map<String, String>>() {}.type
                )
                val results = Gson().fromJson<Map<String, String>>(
                    calculation.resultData,
                    object : com.google.gson.reflect.TypeToken<Map<String, String>>() {}.type
                )

                PdfExportManager.exportGenericCalculation(
                    context,
                    calculation.calculationType,
                    params,
                    results,
                    calculation.projectName
                )
                // Show success message
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun exportToExcel(context: Context) {
        viewModelScope.launch {
            try {
                val data = _calculations.value.map { calc ->
                    calc.calculationType to Gson().fromJson<Map<String, String>>(
                        calc.inputParams,
                        object : com.google.gson.reflect.TypeToken<Map<String, String>>() {}.type
                    )
                }
                ExcelExportManager.exportCalculationHistory(context, data)
                // Show success message
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun deleteCalculation(calculation: CalculationEntity) {
        viewModelScope.launch {
            _calculations.value = _calculations.value.filter { it.id != calculation.id }
        }
    }

    fun deleteAllCalculations() {
        viewModelScope.launch {
            _calculations.value = emptyList()
        }
    }

    fun toggleFavorite(calculation: CalculationEntity) {
        viewModelScope.launch {
            _calculations.value = _calculations.value.map {
                if (it.id == calculation.id) {
                    it.copy(isFavorite = !it.isFavorite)
                } else it
            }
        }
    }
}

class ProjectViewModel : ViewModel() {
    private val _projects = MutableStateFlow<List<ProjectEntity>>(emptyList())
    val projects: StateFlow<List<ProjectEntity>> = _projects

    init {
        loadProjects()
    }

    private fun loadProjects() {
        viewModelScope.launch {
            // TODO: Load from repository
            _projects.value = emptyList()
        }
    }

    fun saveProject(project: ProjectEntity) {
        viewModelScope.launch {
            val newProject = project.copy(id = System.currentTimeMillis())
            _projects.value = _projects.value + newProject
        }
    }

    fun updateProject(project: ProjectEntity) {
        viewModelScope.launch {
            _projects.value = _projects.value.map {
                if (it.id == project.id) project else it
            }
        }
    }

    fun deleteProject(project: ProjectEntity) {
        viewModelScope.launch {
            _projects.value = _projects.value.filter { it.id != project.id }
        }
    }
}

class SettingsViewModel : ViewModel() {
    private val _defaultVoltage = MutableStateFlow(400.0)
    val defaultVoltage: StateFlow<Double> = _defaultVoltage

    private val _defaultPowerFactor = MutableStateFlow(0.85)
    val defaultPowerFactor: StateFlow<Double> = _defaultPowerFactor

    private val _defaultTemperature = MutableStateFlow(30.0)
    val defaultTemperature: StateFlow<Double> = _defaultTemperature

    private val _maxVoltageDrop = MutableStateFlow(3.0)
    val maxVoltageDrop: StateFlow<Double> = _maxVoltageDrop

    private val _defaultCurrency = MutableStateFlow("TRY")
    val defaultCurrency: StateFlow<String> = _defaultCurrency

    fun setDefaultVoltage(value: Double) {
        _defaultVoltage.value = value
        // TODO: Save to DataStore
    }

    fun setDefaultPowerFactor(value: Double) {
        _defaultPowerFactor.value = value
        // TODO: Save to DataStore
    }

    fun setDefaultTemperature(value: Double) {
        _defaultTemperature.value = value
        // TODO: Save to DataStore
    }

    fun setMaxVoltageDrop(value: Double) {
        _maxVoltageDrop.value = value
        // TODO: Save to DataStore
    }

    fun setDefaultCurrency(value: String) {
        _defaultCurrency.value = value
        // TODO: Save to DataStore
    }

    fun resetToDefaults() {
        _defaultVoltage.value = 400.0
        _defaultPowerFactor.value = 0.85
        _defaultTemperature.value = 30.0
        _maxVoltageDrop.value = 3.0
        _defaultCurrency.value = "TRY"
        // TODO: Save to DataStore
    }
}

