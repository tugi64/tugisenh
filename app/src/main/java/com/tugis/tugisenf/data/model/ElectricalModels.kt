package com.tugis.tugisenf.data.model

/**
 * Kablo kesit standart değerleri
 */
data class CableCrossSection(
    val value: Double,
    val displayText: String
) {
    companion object {
        val STANDARD_SECTIONS = listOf(
            CableCrossSection(1.5, "1.5 mm²"),
            CableCrossSection(2.5, "2.5 mm²"),
            CableCrossSection(4.0, "4 mm²"),
            CableCrossSection(6.0, "6 mm²"),
            CableCrossSection(10.0, "10 mm²"),
            CableCrossSection(16.0, "16 mm²"),
            CableCrossSection(25.0, "25 mm²"),
            CableCrossSection(35.0, "35 mm²"),
            CableCrossSection(50.0, "50 mm²"),
            CableCrossSection(70.0, "70 mm²"),
            CableCrossSection(95.0, "95 mm²"),
            CableCrossSection(120.0, "120 mm²"),
            CableCrossSection(150.0, "150 mm²"),
            CableCrossSection(185.0, "185 mm²"),
            CableCrossSection(240.0, "240 mm²"),
            CableCrossSection(300.0, "300 mm²"),
            CableCrossSection(400.0, "400 mm²"),
            CableCrossSection(500.0, "500 mm²"),
            CableCrossSection(630.0, "630 mm²")
        )
    }
}

/**
 * Kablo tipi
 */
enum class CableType(val displayName: String, val resistivity: Double) {
    NYM("NYM (PVC İzoleli)", 0.0175),
    NYY("NYY (PVC Kılıflı)", 0.0175),
    NYAF("NYAF (Esnek)", 0.0175),
    XVB("XVB (XLPE İzoleli)", 0.0175),
    NA2XY("NA2XY (Alüminyum)", 0.0283)
}

/**
 * Montaj şekli
 */
enum class InstallationType(val displayName: String, val correctionFactor: Double) {
    IN_AIR("Havada Serbest", 1.0),
    IN_CONDUIT("Boru İçinde", 0.8),
    IN_CABLE_TRAY("Kablo Kanalında", 0.85),
    BURIED_IN_GROUND("Toprak Altında", 0.9),
    ON_WALL("Duvar Üzerinde", 0.95),
    IN_INSULATION("İzolasyon İçinde", 0.7)
}

/**
 * Faz tipi
 */
enum class PhaseType(val displayName: String, val voltageMultiplier: Double) {
    SINGLE_PHASE("1 Faz (220V)", 1.0),
    THREE_PHASE("3 Faz (380V)", 1.732) // √3
}

/**
 * Kablo hesaplama sonucu
 */
data class CableCalculationResult(
    val requiredCrossSection: Double,
    val recommendedCrossSection: CableCrossSection,
    val voltageDrop: Double,
    val voltageDropPercentage: Double,
    val maxCurrent: Double,
    val powerLoss: Double,
    val isAcceptable: Boolean,
    val warnings: List<String> = emptyList(),
    val details: Map<String, String> = emptyMap()
)

/**
 * Güç hesaplama sonucu
 */
data class PowerCalculationResult(
    val activePower: Double,      // P (Watt)
    val reactivePower: Double,    // Q (VAR)
    val apparentPower: Double,    // S (VA)
    val powerFactor: Double,      // cos φ
    val current: Double,          // I (Amper)
    val voltage: Double,          // U (Volt)
    val efficiency: Double = 1.0  // Verim
)

/**
 * Motor hesaplama parametreleri
 */
data class MotorParameters(
    val power: Double,              // Güç (kW)
    val voltage: Double,            // Gerilim (V)
    val powerFactor: Double,        // cos φ
    val efficiency: Double,         // Verim
    val startingMethod: MotorStartingMethod,
    val serviceType: MotorServiceType
)

/**
 * Motor çalıştırma yöntemi
 */
enum class MotorStartingMethod(val displayName: String, val currentMultiplier: Double) {
    DIRECT_ON_LINE("Direkt (DOL)", 6.0),
    STAR_DELTA("Yıldız-Üçgen (Y-Δ)", 2.0),
    SOFT_STARTER("Soft Starter", 3.0),
    VFD("Frekans Konvertör (VFD)", 1.5)
}

/**
 * Motor kullanım tipi
 */
enum class MotorServiceType(val displayName: String, val usageFactor: Double) {
    CONTINUOUS("Sürekli Çalışma", 1.0),
    INTERMITTENT("Aralıklı Çalışma", 0.75),
    SHORT_TIME("Kısa Süreli", 0.5)
}

/**
 * Kompanzasyon hesaplama sonucu
 */
data class CompensationResult(
    val requiredCapacitance: Double,  // Gerekli kapasite (kVAR)
    val currentPowerFactor: Double,   // Mevcut cos φ
    val targetPowerFactor: Double,    // Hedef cos φ
    val activePower: Double,          // Aktif güç (kW)
    val beforeReactivePower: Double,  // Önceki reaktif güç (kVAR)
    val afterReactivePower: Double,   // Sonraki reaktif güç (kVAR)
    val energySaving: Double,         // Enerji tasarrufu (%)
    val paybackPeriod: Double = 0.0   // Amortisman süresi (ay)
)


/**
 * Koruma cihazı tipi
 */
enum class ProtectionDeviceType(val displayName: String) {
    MCB("Otomatik Sigorta (MCB)"),
    MCCB("Kompakt Şalter (MCCB)"),
    ACB("Hava Kesici (ACB)"),
    FUSE("Sigorta"),
    RCD("Kaçak Akım Rölesi (RCD)"),
    THERMAL_RELAY("Termal Röle")
}

/**
 * Koruma cihazı seçim sonucu
 */
data class ProtectionDeviceResult(
    val deviceType: ProtectionDeviceType,
    val nominalCurrent: Double,
    val breakingCapacity: Double,
    val tripCurve: String,
    val poles: Int,
    val remarks: List<String> = emptyList()
)

/**
 * Ohm Kanunu Parametreleri
 */
data class OhmLawParameters(
    val voltage: Double? = null,
    val current: Double? = null,
    val resistance: Double? = null
)

data class OhmLawResult(
    val voltage: Double,
    val current: Double,
    val resistance: Double,
    val power: Double
)

/**
 * Gerilim Düşümü Parametreleri
 */
data class VoltageDropParameters(
    val current: Double,
    val length: Double,
    val cableSection: CableCrossSection,
    val phaseType: PhaseType,
    val powerFactor: Double = 0.8,
    val temperature: Double = 30.0
)

data class VoltageDropResult(
    val voltageDrop: Double,
    val voltageDropPercentage: Double,
    val powerLoss: Double,
    val isAcceptable: Boolean,
    val recommendations: List<String>
)

/**
 * Kısa Devre Hesabı Parametreleri
 */
data class ShortCircuitParameters(
    val systemVoltage: Double,
    val transformerPower: Double, // kVA
    val transformerImpedance: Double, // %
    val cableLength: Double,
    val cableSection: CableCrossSection,
    val sourceShortCircuitPower: Double? = null
)

data class ShortCircuitResult(
    val shortCircuitCurrent: Double, // kA
    val peakCurrent: Double, // kA
    val thermalStress: Double,
    val minimumBreakerRating: Double,
    val breakingCapacity: Double,
    val warnings: List<String>
)

/**
 * Aydınlatma Hesabı Parametreleri
 */
data class LightingParameters(
    val roomLength: Double,
    val roomWidth: Double,
    val roomHeight: Double,
    val workPlaneHeight: Double = 0.85,
    val requiredIlluminance: Double, // lux
    val luminaireFlux: Double, // lumen
    val maintenanceFactor: Double = 0.8,
    val utilizationFactor: Double = 0.5
)

data class LightingResult(
    val numberOfLuminaires: Int,
    val actualIlluminance: Double,
    val luminaireSpacing: Double,
    val totalPower: Double,
    val powerDensity: Double, // W/m²
    val layout: String
)

/**
 * Trafo Hesabı Parametreleri
 */
data class TransformerParameters(
    val primaryVoltage: Double,
    val secondaryVoltage: Double,
    val power: Double, // kVA
    val loadFactor: Double = 0.8,
    val impedance: Double = 4.0, // %
    val frequency: Double = 50.0
)

data class TransformerResult(
    val primaryCurrent: Double,
    val secondaryCurrent: Double,
    val noLoadLoss: Double,
    val loadLoss: Double,
    val efficiency: Double,
    val voltageRegulation: Double,
    val shortCircuitCurrent: Double
)

/**
 * Topraklama Hesabı Parametreleri
 */
data class GroundingParameters(
    val soilResistivity: Double, // Ω·m
    val rodLength: Double = 2.4, // m
    val rodDiameter: Double = 0.016, // m
    val numberOfRods: Int = 1,
    val rodSpacing: Double = 3.0, // m
    val requiredResistance: Double = 10.0 // Ω
)

data class GroundingResult(
    val totalResistance: Double,
    val isAcceptable: Boolean,
    val recommendedRods: Int,
    val touchVoltage: Double,
    val stepVoltage: Double,
    val recommendations: List<String>
)
