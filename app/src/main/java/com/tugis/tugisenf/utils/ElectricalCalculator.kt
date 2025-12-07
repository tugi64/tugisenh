package com.tugis.tugisenf.utils

import com.tugis.tugisenf.data.model.*
import kotlin.math.*

/**
 * Elektrik hesaplamaları için temel hesaplama motoru
 * B-PRO EDS programı referans alınarak hazırlanmıştır
 */
object ElectricalCalculator {

    // Sabitler
    const val COPPER_RESISTIVITY = 0.0175 // Ω·mm²/m at 20°C
    const val ALUMINUM_RESISTIVITY = 0.0283 // Ω·mm²/m at 20°C
    const val MAX_VOLTAGE_DROP_PERCENT = 3.0 // Maksimum %3 gerilim düşümü
    const val EARTH_FACTOR = 1.0 // Topraklama faktörü

    // Yardımcı fonksiyonlar
    private fun getTempCorrectionFactor(ambientTemp: Double): Double {
        return when {
            ambientTemp <= 30 -> 1.0
            ambientTemp <= 40 -> 0.94
            ambientTemp <= 50 -> 0.87
            ambientTemp <= 60 -> 0.79
            else -> 0.71
        }
    }

    private fun getCrossSectionFromCurrent(current: Double, cableType: CableType): Double {
        // Basitleştirilmiş akım taşıma kapasitesi (A) -> kesit (mm²)
        return when {
            current <= 15 -> 1.5
            current <= 20 -> 2.5
            current <= 25 -> 4.0
            current <= 32 -> 6.0
            current <= 40 -> 10.0
            current <= 50 -> 16.0
            current <= 63 -> 25.0
            current <= 80 -> 35.0
            current <= 100 -> 50.0
            current <= 125 -> 70.0
            current <= 160 -> 95.0
            current <= 200 -> 120.0
            current <= 250 -> 150.0
            current <= 315 -> 185.0
            current <= 400 -> 240.0
            else -> 300.0
        }
    }

    private fun getNextStandardCrossSection(requiredSection: Double): CableCrossSection {
        val standard = CableCrossSection.STANDARD_SECTIONS.firstOrNull { it.value >= requiredSection }
        return standard ?: CableCrossSection.STANDARD_SECTIONS.last()
    }

    private fun getMaxCurrentForCrossSection(
        crossSection: Double,
        cableType: CableType,
        installationType: InstallationType,
        tempFactor: Double
    ): Double {
        val baseCurrentTable = mapOf(
            1.5 to 15.5, 2.5 to 21.0, 4.0 to 28.0, 6.0 to 36.0,
            10.0 to 50.0, 16.0 to 68.0, 25.0 to 89.0, 35.0 to 110.0,
            50.0 to 134.0, 70.0 to 171.0, 95.0 to 207.0, 120.0 to 239.0,
            150.0 to 271.0, 185.0 to 311.0, 240.0 to 362.0, 300.0 to 419.0
        )
        val baseCurrent = baseCurrentTable[crossSection] ?: (crossSection * 2.5)
        return baseCurrent * installationType.correctionFactor * tempFactor
    }

    /**
     * Kablo kesiti hesaplama
     * P: Güç (W)
     * L: Uzunluk (m)
     * U: Gerilim (V)
     * cosφ: Güç faktörü
     * phaseType: Faz tipi
     * cableType: Kablo tipi
     * installationType: Montaj şekli
     * ambientTemp: Ortam sıcaklığı (°C)
     */
    fun calculateCableCrossSection(
        power: Double,
        length: Double,
        voltage: Double,
        powerFactor: Double,
        phaseType: PhaseType,
        cableType: CableType,
        installationType: InstallationType,
        ambientTemp: Double = 30.0,
        maxVoltageDrop: Double = MAX_VOLTAGE_DROP_PERCENT
    ): CableCalculationResult {

        // Akım hesaplama
        val current = when (phaseType) {
            PhaseType.SINGLE_PHASE -> power / (voltage * powerFactor)
            PhaseType.THREE_PHASE -> power / (phaseType.voltageMultiplier * voltage * powerFactor)
        }

        // Sıcaklık düzeltme faktörü
        val tempFactor = getTempCorrectionFactor(ambientTemp)

        // Düzeltilmiş akım
        val correctedCurrent = current / (installationType.correctionFactor * tempFactor)

        // Gerilim düşümü için kesit hesabı
        val voltageDropValue = (maxVoltageDrop / 100.0) * voltage

        val crossSectionByVoltageDrop = when (phaseType) {
            PhaseType.SINGLE_PHASE ->
                (2 * cableType.resistivity * current * length) / voltageDropValue
            PhaseType.THREE_PHASE ->
                (phaseType.voltageMultiplier * cableType.resistivity * current * length) / voltageDropValue
        }

        // Akım taşıma kapasitesine göre kesit
        val crossSectionByCurrent = getCrossSectionFromCurrent(correctedCurrent, cableType)

        // En büyük kesiti al
        val requiredCrossSection = max(crossSectionByVoltageDrop, crossSectionByCurrent)

        // Standart kesite yuvarla
        val recommendedSection = getNextStandardCrossSection(requiredCrossSection)

        // Gerçek gerilim düşümünü hesapla
        val actualVoltageDrop = when (phaseType) {
            PhaseType.SINGLE_PHASE ->
                (2 * cableType.resistivity * current * length) / recommendedSection.value
            PhaseType.THREE_PHASE ->
                (phaseType.voltageMultiplier * cableType.resistivity * current * length) / recommendedSection.value
        }

        val voltageDropPercent = (actualVoltageDrop / voltage) * 100

        // Güç kaybı
        val resistance = (cableType.resistivity * length) / recommendedSection.value
        val powerLoss = current * current * resistance * (if (phaseType == PhaseType.THREE_PHASE) 3.0 else 2.0)

        // Maksimum akım kapasitesi
        val maxCurrent = getMaxCurrentForCrossSection(
            recommendedSection.value,
            cableType,
            installationType,
            tempFactor
        )

        // Uyarılar
        val warnings = mutableListOf<String>()
        if (voltageDropPercent > maxVoltageDrop) {
            warnings.add("Gerilim düşümü limiti aşıldı: %.2f%%".format(voltageDropPercent))
        }
        if (current > maxCurrent * 0.9) {
            warnings.add("Akım kapasitesi limite yakın")
        }
        if (ambientTemp > 40) {
            warnings.add("Yüksek ortam sıcaklığı tespit edildi")
        }

        val isAcceptable = voltageDropPercent <= maxVoltageDrop && current <= maxCurrent

        val details = mapOf(
            "Hesaplanan Akım" to "%.2f A".format(current),
            "Düzeltilmiş Akım" to "%.2f A".format(correctedCurrent),
            "Kesit (Gerilim Düşümü)" to "%.2f mm²".format(crossSectionByVoltageDrop),
            "Kesit (Akım Kapasitesi)" to "%.2f mm²".format(crossSectionByCurrent),
            "Sıcaklık Faktörü" to "%.3f".format(tempFactor),
            "Montaj Faktörü" to "%.3f".format(installationType.correctionFactor),
            "Kablo Direnci" to "%.4f Ω".format(resistance)
        )

        return CableCalculationResult(
            requiredCrossSection = requiredCrossSection,
            recommendedCrossSection = recommendedSection,
            voltageDrop = actualVoltageDrop,
            voltageDropPercentage = voltageDropPercent,
            maxCurrent = maxCurrent,
            powerLoss = powerLoss,
            isAcceptable = isAcceptable,
            warnings = warnings,
            details = details
        )
    }

    /**
     * Güç hesaplamaları
     */
    fun calculatePower(
        voltage: Double,
        current: Double,
        powerFactor: Double,
        phaseType: PhaseType,
        efficiency: Double = 1.0
    ): PowerCalculationResult {

        val apparentPower = when (phaseType) {
            PhaseType.SINGLE_PHASE -> voltage * current
            PhaseType.THREE_PHASE -> phaseType.voltageMultiplier * voltage * current
        }

        val activePower = apparentPower * powerFactor * efficiency
        val reactivePower = sqrt(apparentPower.pow(2.0) - activePower.pow(2.0))

        return PowerCalculationResult(
            activePower = activePower,
            reactivePower = reactivePower,
            apparentPower = apparentPower,
            powerFactor = powerFactor,
            current = current,
            voltage = voltage,
            efficiency = efficiency
        )
    }

    /**
     * Motor hesaplamaları
     */
    fun calculateMotorParameters(params: MotorParameters): PowerCalculationResult {
        // Motor gücünü Watt'a çevir
        val powerInWatts = params.power * 1000

        // Nominal akım hesabı (3 faz için)
        val nominalCurrent = powerInWatts / (sqrt(3.0) * params.voltage * params.powerFactor * params.efficiency)

        // Kalkış akımı
        val startingCurrent = nominalCurrent * params.startingMethod.currentMultiplier

        return PowerCalculationResult(
            activePower = powerInWatts,
            reactivePower = powerInWatts * tan(acos(params.powerFactor)),
            apparentPower = powerInWatts / params.powerFactor,
            powerFactor = params.powerFactor,
            current = nominalCurrent,
            voltage = params.voltage,
            efficiency = params.efficiency
        )
    }

    /**
     * Kompanzasyon hesaplama
     */
    fun calculateCompensation(
        activePower: Double,        // kW
        currentPowerFactor: Double, // mevcut cos φ
        targetPowerFactor: Double   // hedef cos φ
    ): CompensationResult {

        val currentAngle = acos(currentPowerFactor)
        val targetAngle = acos(targetPowerFactor)

        val beforeReactivePower = activePower * tan(currentAngle)
        val afterReactivePower = activePower * tan(targetAngle)

        val requiredCapacitance = beforeReactivePower - afterReactivePower

        // Enerji tasarrufu hesabı
        val beforeCurrent = activePower / (sqrt(3.0) * 0.4 * currentPowerFactor) // 400V varsayımı
        val afterCurrent = activePower / (sqrt(3.0) * 0.4 * targetPowerFactor)
        val energySaving = ((beforeCurrent - afterCurrent) / beforeCurrent) * 100

        return CompensationResult(
            requiredCapacitance = requiredCapacitance,
            currentPowerFactor = currentPowerFactor,
            targetPowerFactor = targetPowerFactor,
            activePower = activePower,
            beforeReactivePower = beforeReactivePower,
            afterReactivePower = afterReactivePower,
            energySaving = energySaving
        )
    }

    /**
     * Gerilim düşümü hesaplama
     */
    fun calculateVoltageDrop(
        current: Double,
        length: Double,
        crossSection: Double,
        phaseType: PhaseType,
        resistivity: Double = COPPER_RESISTIVITY
    ): Double {
        return when (phaseType) {
            PhaseType.SINGLE_PHASE -> (2 * resistivity * current * length) / crossSection
            PhaseType.THREE_PHASE -> (sqrt(3.0) * resistivity * current * length) / crossSection
        }
    }

    /**
     * Kısa devre akımı hesaplama
     */
    fun calculateShortCircuitCurrent(
        voltage: Double,
        impedanceValue: Double
    ): Double {
        return voltage / impedanceValue
    }

    /**
     * Topraklama direnci hesaplama
     */
    fun calculateEarthingResistance(
        soilResistivity: Double,  // Ω·m
        rodLength: Double,        // m
        rodDiameter: Double       // m
    ): Double {
        return (soilResistivity / (2 * PI * rodLength)) * ln((4 * rodLength) / rodDiameter)
    }

    /**
     * Ohm Kanunu Hesaplamaları
     * V = I * R, P = V * I
     */
    fun calculateOhmLaw(params: OhmLawParameters): OhmLawResult {
        val (v, i, r) = when {
            params.voltage != null && params.current != null -> {
                Triple(params.voltage, params.current, params.voltage / params.current)
            }
            params.voltage != null && params.resistance != null -> {
                Triple(params.voltage, params.voltage / params.resistance, params.resistance)
            }
            params.current != null && params.resistance != null -> {
                Triple(params.current * params.resistance, params.current, params.resistance)
            }
            else -> throw IllegalArgumentException("En az iki parametre girilmelidir")
        }

        return OhmLawResult(
            voltage = v,
            current = i,
            resistance = r,
            power = v * i
        )
    }

    /**
     * Gerilim Düşümü Hesabı
     */
    fun calculateVoltageDrop(params: VoltageDropParameters): VoltageDropResult {
        val resistance = (0.0175 * (1 + 0.004 * (params.temperature - 20))) / params.cableSection.value
        val inductance = 0.08 // mΩ/m (ortalama)

        val voltageDropPerPhase = if (params.phaseType == PhaseType.THREE_PHASE) {
            params.current * params.length * (resistance * params.powerFactor + inductance * kotlin.math.sin(kotlin.math.acos(params.powerFactor))) / 1000.0
        } else {
            2.0 * params.current * params.length * resistance / 1000.0
        }

        val systemVoltage = if (params.phaseType == PhaseType.THREE_PHASE) 400.0 else 230.0
        val dropPercentage = (voltageDropPerPhase / systemVoltage) * 100.0
        val powerLoss = params.current * params.current * resistance * params.length / 1000.0

        val recommendations = mutableListOf<String>()
        val isAcceptable = dropPercentage <= 3.0

        if (!isAcceptable) {
            recommendations.add("Gerilim düşümü %3'ü aşıyor, daha büyük kesit kullanın")
        }
        if (powerLoss > 100) {
            recommendations.add("Güç kaybı yüksek, enerji verimliliği düşük")
        }

        return VoltageDropResult(
            voltageDrop = voltageDropPerPhase,
            voltageDropPercentage = dropPercentage,
            powerLoss = powerLoss,
            isAcceptable = isAcceptable,
            recommendations = recommendations
        )
    }

    /**
     * Kısa Devre Hesabı
     */
    fun calculateShortCircuit(params: ShortCircuitParameters): ShortCircuitResult {
        val baseImpedance = (params.systemVoltage * params.systemVoltage) / params.transformerPower
        val transformerImpedanceOhm = baseImpedance * (params.transformerImpedance / 100.0)

        val cableResistance = (0.0175 * params.cableLength) / params.cableSection.value / 1000.0
        val cableReactance = (0.08 * params.cableLength) / 1000.0

        val totalImpedance = sqrt(
            (transformerImpedanceOhm + cableResistance).pow(2.0) +
            cableReactance.pow(2.0)
        )

        val shortCircuitCurrentKA = (params.systemVoltage / (kotlin.math.sqrt(3.0) * totalImpedance)) / 1000.0
        val peakCurrent = shortCircuitCurrentKA * 2.5 // Peak factor

        val thermalStress = shortCircuitCurrentKA * shortCircuitCurrentKA * 1.0 // 1 saniye için
        val minimumBreakerRating = shortCircuitCurrentKA * 1.5

        val warnings = mutableListOf<String>()
        if (shortCircuitCurrentKA > 25.0) {
            warnings.add("Kısa devre akımı çok yüksek, özel koruma gerekli")
        }
        if (params.cableSection.value < 10.0) {
            warnings.add("Küçük kesitli kablolarda kısa devre riski yüksek")
        }

        return ShortCircuitResult(
            shortCircuitCurrent = shortCircuitCurrentKA,
            peakCurrent = peakCurrent,
            thermalStress = thermalStress,
            minimumBreakerRating = minimumBreakerRating,
            breakingCapacity = shortCircuitCurrentKA * 1.2,
            warnings = warnings
        )
    }

    /**
     * Aydınlatma Hesabı (Lumen Metodu)
     */
    fun calculateLighting(params: LightingParameters): LightingResult {
        val roomArea = params.roomLength * params.roomWidth
        val mountingHeight = params.roomHeight - params.workPlaneHeight

        val roomIndex = roomArea / (mountingHeight * (params.roomLength + params.roomWidth))

        val numberOfLuminaires = (params.requiredIlluminance * roomArea) /
            (params.luminaireFlux * params.maintenanceFactor * params.utilizationFactor)

        val actualNumber = kotlin.math.ceil(numberOfLuminaires).toInt()
        val actualIlluminance = (actualNumber.toDouble() * params.luminaireFlux * params.maintenanceFactor * params.utilizationFactor) / roomArea

        val luminairePerRow = kotlin.math.sqrt(actualNumber.toDouble()).toInt()
        val spacing = kotlin.math.min(params.roomLength, params.roomWidth) / luminairePerRow.toDouble()

        val powerPerLuminaire = 36.0 // Örnek: 36W LED
        val totalPower = actualNumber.toDouble() * powerPerLuminaire
        val powerDensity = totalPower / roomArea

        val layout = "${luminairePerRow} x ${kotlin.math.ceil(actualNumber.toDouble() / luminairePerRow).toInt()} düzen"

        return LightingResult(
            numberOfLuminaires = actualNumber,
            actualIlluminance = actualIlluminance,
            luminaireSpacing = spacing,
            totalPower = totalPower,
            powerDensity = powerDensity,
            layout = layout
        )
    }

    /**
     * Trafo Hesabı
     */
    fun calculateTransformer(params: TransformerParameters): TransformerResult {
        val primaryCurrent = (params.power * 1000) / (kotlin.math.sqrt(3.0) * params.primaryVoltage)
        val secondaryCurrent = (params.power * 1000) / (kotlin.math.sqrt(3.0) * params.secondaryVoltage)

        val noLoadLoss = params.power * 0.003 // %0.3 boşta kayıp
        val loadLoss = params.power * params.loadFactor * params.loadFactor * 0.01 // %1 yükte kayıp

        val totalLoss = noLoadLoss + loadLoss
        val outputPower = params.power * params.loadFactor
        val efficiency = (outputPower / (outputPower + totalLoss)) * 100

        val voltageRegulation = (params.impedance / 100) * params.loadFactor * 100

        val shortCircuitCurrent = (params.power * 1000) / (kotlin.math.sqrt(3.0) * params.secondaryVoltage * (params.impedance / 100))

        return TransformerResult(
            primaryCurrent = primaryCurrent,
            secondaryCurrent = secondaryCurrent,
            noLoadLoss = noLoadLoss,
            loadLoss = loadLoss,
            efficiency = efficiency,
            voltageRegulation = voltageRegulation,
            shortCircuitCurrent = shortCircuitCurrent / 1000 // kA
        )
    }

    /**
     * Topraklama Hesabı
     */
    fun calculateGrounding(params: GroundingParameters): GroundingResult {
        // Tek çubuk direnci
        val singleRodResistance = (params.soilResistivity / (2 * kotlin.math.PI * params.rodLength)) *
            kotlin.math.ln(4 * params.rodLength / params.rodDiameter)

        // Çoklu çubuk için direnç azaltma faktörü
        val efficiencyFactor = when (params.numberOfRods) {
            1 -> 1.0
            2 -> 0.59
            3 -> 0.43
            4 -> 0.35
            else -> 0.30
        }

        val totalResistance = (singleRodResistance / params.numberOfRods) / efficiencyFactor
        val isAcceptable = totalResistance <= params.requiredResistance

        val recommendedRods = if (!isAcceptable) {
            kotlin.math.ceil((singleRodResistance / params.requiredResistance) * 2).toInt()
        } else {
            params.numberOfRods
        }

        val faultCurrent = 230.0 / totalResistance // Varsayılan arıza akımı
        val touchVoltage = faultCurrent * totalResistance * 0.5
        val stepVoltage = faultCurrent * totalResistance * 0.3

        val recommendations = mutableListOf<String>()
        if (!isAcceptable) {
            recommendations.add("Topraklama direnci yüksek, $recommendedRods çubuk önerilir")
        }
        if (touchVoltage > 50) {
            recommendations.add("Dokunma gerilimi yüksek, ek önlem gerekli")
        }
        if (params.soilResistivity > 500) {
            recommendations.add("Toprak direnci yüksek, kimyasal iyileştirme yapılmalı")
        }

        return GroundingResult(
            totalResistance = totalResistance,
            isAcceptable = isAcceptable,
            recommendedRods = recommendedRods,
            touchVoltage = touchVoltage,
            stepVoltage = stepVoltage,
            recommendations = recommendations
        )
    }
}
