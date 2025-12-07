package com.tugis.tugisenf.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tugis.tugisenf.data.model.*
import com.tugis.tugisenf.utils.ElectricalCalculator
import com.tugis.tugisenf.data.repository.CalculationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Kablo hesaplamaları için ViewModel
 */
class CableViewModel : ViewModel() {

    private val _calculationResult = MutableStateFlow<CableCalculationResult?>(null)
    val calculationResult: StateFlow<CableCalculationResult?> = _calculationResult.asStateFlow()

    private val _isCalculating = MutableStateFlow(false)
    val isCalculating: StateFlow<Boolean> = _isCalculating.asStateFlow()

    // Hata/uyarı mesajı UI'ya iletmek için
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun setError(message: String) {
        _errorMessage.value = message
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun calculateCable(
        power: Double,
        length: Double,
        voltage: Double,
        powerFactor: Double,
        phaseType: PhaseType,
        cableType: CableType,
        installationType: InstallationType,
        ambientTemp: Double = 30.0
    ) {
        // Basit giriş doğrulamaları (aynı zamanda UI tarafında da kontrol yapılabilir)
        if (voltage <= 0.0) {
            setError("Geçersiz gerilim değeri")
            return
        }
        if (length <= 0.0) {
            setError("Geçersiz uzunluk değeri")
            return
        }
        if (powerFactor <= 0.0 || powerFactor > 1.0) {
            setError("Güç faktörü 0.0 - 1.0 arasında olmalıdır")
            return
        }
        if (ambientTemp < -40 || ambientTemp > 150) {
            setError("Ortam sıcaklığı mantıksız")
            return
        }

        viewModelScope.launch {
            _isCalculating.value = true
            try {
                // try/catch ile hesaplama istisnalarını yakala
                val result = try {
                    ElectricalCalculator.calculateCableCrossSection(
                        power = power,
                        length = length,
                        voltage = voltage,
                        powerFactor = powerFactor,
                        phaseType = phaseType,
                        cableType = cableType,
                        installationType = installationType,
                        ambientTemp = ambientTemp
                    )
                } catch (e: Exception) {
                    setError("Hesaplama sırasında hata: ${e.message}")
                    null
                }

                result?.let { _calculationResult.value = it }
            } finally {
                _isCalculating.value = false
            }
        }
    }

    fun clearResult() {
        _calculationResult.value = null
    }

    // Basit kaydetme fonksiyonu
    fun saveCalculation(result: CableCalculationResult) {
        // TODO: Repository implementation - needs context
        // CalculationRepository(context).saveCalculation(result)
    }

    fun saveLastCalculation() {
        _calculationResult.value?.let {
            saveCalculation(it)
        }
    }
}

/**
 * Güç hesaplamaları için ViewModel
 */
class PowerViewModel : ViewModel() {

    private val _calculationResult = MutableStateFlow<PowerCalculationResult?>(null)
    val calculationResult: StateFlow<PowerCalculationResult?> = _calculationResult.asStateFlow()

    private val _isCalculating = MutableStateFlow(false)
    val isCalculating: StateFlow<Boolean> = _isCalculating.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun setError(message: String) {
        _errorMessage.value = message
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun calculatePower(
        voltage: Double,
        current: Double,
        powerFactor: Double,
        phaseType: PhaseType,
        efficiency: Double = 1.0
    ) {
        if (voltage <= 0.0) {
            setError("Geçersiz gerilim değeri")
            return
        }
        if (current <= 0.0) {
            setError("Geçersiz akım değeri")
            return
        }
        if (powerFactor <= 0.0 || powerFactor > 1.0) {
            setError("Güç faktörü 0.0 - 1.0 arasında olmalıdır")
            return
        }

        viewModelScope.launch {
            _isCalculating.value = true
            try {
                val result = try {
                    ElectricalCalculator.calculatePower(
                        voltage = voltage,
                        current = current,
                        powerFactor = powerFactor,
                        phaseType = phaseType,
                        efficiency = efficiency
                    )
                } catch (e: Exception) {
                    setError("Hesaplama sırasında hata: ${e.message}")
                    null
                }
                result?.let { _calculationResult.value = it }
            } finally {
                _isCalculating.value = false
            }
        }
    }

    fun calculateFromPower(
        power: Double,
        voltage: Double,
        powerFactor: Double,
        phaseType: PhaseType
    ) {
        if (voltage <= 0.0) {
            setError("Geçersiz gerilim değeri")
            return
        }
        if (power <= 0.0) {
            setError("Geçersiz güç değeri")
            return
        }
        if (powerFactor <= 0.0 || powerFactor > 1.0) {
            setError("Güç faktörü 0.0 - 1.0 arasında olmalıdır")
            return
        }

        viewModelScope.launch {
            _isCalculating.value = true
            try {
                val current = when (phaseType) {
                    PhaseType.SINGLE_PHASE -> power / (voltage * powerFactor)
                    PhaseType.THREE_PHASE -> power / (phaseType.voltageMultiplier * voltage * powerFactor)
                }

                val result = try {
                    ElectricalCalculator.calculatePower(
                        voltage = voltage,
                        current = current,
                        powerFactor = powerFactor,
                        phaseType = phaseType
                    )
                } catch (e: Exception) {
                    setError("Hesaplama sırasında hata: ${e.message}")
                    null
                }
                result?.let { _calculationResult.value = it }
            } finally {
                _isCalculating.value = false
            }
        }
    }

    fun clearResult() {
        _calculationResult.value = null
    }
}

/**
 * Motor hesaplamaları için ViewModel
 */
class MotorViewModel : ViewModel() {

    private val _calculationResult = MutableStateFlow<PowerCalculationResult?>(null)
    val calculationResult: StateFlow<PowerCalculationResult?> = _calculationResult.asStateFlow()

    private val _isCalculating = MutableStateFlow(false)
    val isCalculating: StateFlow<Boolean> = _isCalculating.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun setError(message: String) { _errorMessage.value = message }
    fun clearError() { _errorMessage.value = null }

    fun calculateMotor(params: MotorParameters) {
        viewModelScope.launch {
            _isCalculating.value = true
            try {
                val result = try {
                    ElectricalCalculator.calculateMotorParameters(params)
                } catch (e: Exception) {
                    setError("Hesaplama sırasında hata: ${e.message}")
                    null
                }
                result?.let { _calculationResult.value = it }
            } finally {
                _isCalculating.value = false
            }
        }
    }

    fun clearResult() {
        _calculationResult.value = null
    }
}

/**
 * Kompanzasyon hesaplamaları için ViewModel
 */
class CompensationViewModel : ViewModel() {

    private val _calculationResult = MutableStateFlow<CompensationResult?>(null)
    val calculationResult: StateFlow<CompensationResult?> = _calculationResult.asStateFlow()

    private val _isCalculating = MutableStateFlow(false)
    val isCalculating: StateFlow<Boolean> = _isCalculating.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun setError(message: String) { _errorMessage.value = message }
    fun clearError() { _errorMessage.value = null }

    fun calculateCompensation(
        activePower: Double,
        currentPowerFactor: Double,
        targetPowerFactor: Double
    ) {
        viewModelScope.launch {
            _isCalculating.value = true
            try {
                val result = try {
                    ElectricalCalculator.calculateCompensation(
                        activePower = activePower,
                        currentPowerFactor = currentPowerFactor,
                        targetPowerFactor = targetPowerFactor
                    )
                } catch (e: Exception) {
                    setError("Hesaplama sırasında hata: ${e.message}")
                    null
                }
                result?.let { _calculationResult.value = it }
            } finally {
                _isCalculating.value = false
            }
        }
    }

    fun clearResult() {
        _calculationResult.value = null
    }
}
