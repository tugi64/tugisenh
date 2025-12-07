package com.tugis.tugisenf.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tugis.tugisenf.data.model.*
import com.tugis.tugisenf.utils.ElectricalCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class OhmLawViewModel : ViewModel() {
    private val _calculationResult = MutableStateFlow<OhmLawResult?>(null)
    val calculationResult: StateFlow<OhmLawResult?> = _calculationResult

    private val _isCalculating = MutableStateFlow(false)
    val isCalculating: StateFlow<Boolean> = _isCalculating

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun calculate(voltage: Double?, current: Double?, resistance: Double?) {
        viewModelScope.launch {
            _isCalculating.value = true
            try {
                val params = OhmLawParameters(voltage, current, resistance)
                val result = ElectricalCalculator.calculateOhmLaw(params)
                _calculationResult.value = result
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Hesaplama hatası"
            } finally {
                _isCalculating.value = false
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}

class ShortCircuitViewModel : ViewModel() {
    private val _calculationResult = MutableStateFlow<ShortCircuitResult?>(null)
    val calculationResult: StateFlow<ShortCircuitResult?> = _calculationResult

    fun calculate(
        systemVoltage: Double,
        transformerPower: Double,
        transformerImpedance: Double,
        cableLength: Double,
        cableSection: CableCrossSection
    ) {
        viewModelScope.launch {
            val params = ShortCircuitParameters(
                systemVoltage = systemVoltage,
                transformerPower = transformerPower,
                transformerImpedance = transformerImpedance,
                cableLength = cableLength,
                cableSection = cableSection
            )
            val result = ElectricalCalculator.calculateShortCircuit(params)
            _calculationResult.value = result
        }
    }
}

class LightingViewModel : ViewModel() {
    private val _calculationResult = MutableStateFlow<LightingResult?>(null)
    val calculationResult: StateFlow<LightingResult?> = _calculationResult

    fun calculate(params: LightingParameters) {
        viewModelScope.launch {
            val result = ElectricalCalculator.calculateLighting(params)
            _calculationResult.value = result
        }
    }
}

class TransformerViewModel : ViewModel() {
    private val _calculationResult = MutableStateFlow<TransformerResult?>(null)
    val calculationResult: StateFlow<TransformerResult?> = _calculationResult

    fun calculate(params: TransformerParameters) {
        viewModelScope.launch {
            val result = ElectricalCalculator.calculateTransformer(params)
            _calculationResult.value = result
        }
    }
}

class GroundingViewModel : ViewModel() {
    private val _calculationResult = MutableStateFlow<GroundingResult?>(null)
    val calculationResult: StateFlow<GroundingResult?> = _calculationResult

    fun calculate(params: GroundingParameters) {
        viewModelScope.launch {
            val result = ElectricalCalculator.calculateGrounding(params)
            _calculationResult.value = result
        }
    }
}

