package com.tugis.tugisenf.data.repository

/**
 * B-PRO EDS Standart Malzeme Katalogları
 * Elektrik Tesisatı Malzeme Listeleri
 */
object MaterialCatalog {

    // Kablo Katalogları
    data class CableSpec(
        val type: String,
        val section: Double,
        val cores: Int,
        val maxCurrent: Double,
        val brand: String = "Türk Prysmian",
        val code: String = ""
    )

    val CABLES = listOf(
        // NYM Kablolar
        CableSpec("NYM", 1.5, 3, 15.5, code = "NYM 3x1.5"),
        CableSpec("NYM", 2.5, 3, 21.0, code = "NYM 3x2.5"),
        CableSpec("NYM", 4.0, 3, 28.0, code = "NYM 3x4"),
        CableSpec("NYM", 6.0, 3, 36.0, code = "NYM 3x6"),
        CableSpec("NYM", 10.0, 3, 50.0, code = "NYM 3x10"),

        // NYY Kablolar
        CableSpec("NYY", 16.0, 4, 68.0, code = "NYY 4x16"),
        CableSpec("NYY", 25.0, 4, 89.0, code = "NYY 4x25"),
        CableSpec("NYY", 35.0, 4, 110.0, code = "NYY 4x35"),
        CableSpec("NYY", 50.0, 4, 134.0, code = "NYY 4x50"),
        CableSpec("NYY", 70.0, 4, 171.0, code = "NYY 4x70"),
        CableSpec("NYY", 95.0, 4, 207.0, code = "NYY 4x95"),
        CableSpec("NYY", 120.0, 4, 239.0, code = "NYY 4x120"),
        CableSpec("NYY", 150.0, 4, 271.0, code = "NYY 4x150"),
        CableSpec("NYY", 185.0, 4, 311.0, code = "NYY 4x185"),
        CableSpec("NYY", 240.0, 4, 362.0, code = "NYY 4x240"),

        // YVV Kablolar (Esnek)
        CableSpec("YVV", 1.5, 3, 15.5, code = "YVV 3x1.5"),
        CableSpec("YVV", 2.5, 3, 21.0, code = "YVV 3x2.5"),
        CableSpec("YVV", 4.0, 3, 28.0, code = "YVV 3x4")
    )

    // Sigorta/Şalter Katalogları
    data class BreakerSpec(
        val type: String, // MCB, MCCB, ACB
        val ratedCurrent: Double,
        val poles: Int,
        val breakingCapacity: Double, // kA
        val curve: String = "C",
        val brand: String = "ABB",
        val model: String = ""
    )

    val BREAKERS = listOf(
        // MCB (Otomatik Sigortalar)
        BreakerSpec("MCB", 6.0, 1, 6.0, "C", "ABB", "S201-C6"),
        BreakerSpec("MCB", 10.0, 1, 6.0, "C", "ABB", "S201-C10"),
        BreakerSpec("MCB", 16.0, 1, 6.0, "C", "ABB", "S201-C16"),
        BreakerSpec("MCB", 20.0, 1, 6.0, "C", "ABB", "S201-C20"),
        BreakerSpec("MCB", 25.0, 1, 6.0, "C", "ABB", "S201-C25"),
        BreakerSpec("MCB", 32.0, 1, 6.0, "C", "ABB", "S201-C32"),
        BreakerSpec("MCB", 40.0, 1, 6.0, "C", "ABB", "S201-C40"),
        BreakerSpec("MCB", 50.0, 1, 6.0, "C", "ABB", "S201-C50"),
        BreakerSpec("MCB", 63.0, 1, 6.0, "C", "ABB", "S201-C63"),

        // MCB 3 Fazlı
        BreakerSpec("MCB", 16.0, 3, 6.0, "C", "ABB", "S203-C16"),
        BreakerSpec("MCB", 20.0, 3, 6.0, "C", "ABB", "S203-C20"),
        BreakerSpec("MCB", 25.0, 3, 6.0, "C", "ABB", "S203-C25"),
        BreakerSpec("MCB", 32.0, 3, 6.0, "C", "ABB", "S203-C32"),
        BreakerSpec("MCB", 40.0, 3, 6.0, "C", "ABB", "S203-C40"),
        BreakerSpec("MCB", 50.0, 3, 6.0, "C", "ABB", "S203-C50"),
        BreakerSpec("MCB", 63.0, 3, 6.0, "C", "ABB", "S203-C63"),

        // MCCB (Kompakt Şalterler)
        BreakerSpec("MCCB", 100.0, 3, 25.0, "TM", "ABB", "T2N160"),
        BreakerSpec("MCCB", 125.0, 3, 25.0, "TM", "ABB", "T2N160"),
        BreakerSpec("MCCB", 160.0, 3, 25.0, "TM", "ABB", "T2N160"),
        BreakerSpec("MCCB", 200.0, 3, 36.0, "TM", "ABB", "T3N250"),
        BreakerSpec("MCCB", 250.0, 3, 36.0, "TM", "ABB", "T3N250"),
        BreakerSpec("MCCB", 320.0, 3, 50.0, "TM", "ABB", "T4N320"),
        BreakerSpec("MCCB", 400.0, 3, 50.0, "TM", "ABB", "T5N400"),
        BreakerSpec("MCCB", 630.0, 3, 65.0, "TM", "ABB", "T6N630"),

        // ACB (Hava Kesiciler)
        BreakerSpec("ACB", 800.0, 4, 65.0, "TM", "ABB", "E1.2N800"),
        BreakerSpec("ACB", 1000.0, 4, 65.0, "TM", "ABB", "E1.2N1000"),
        BreakerSpec("ACB", 1250.0, 4, 65.0, "TM", "ABB", "E1.2N1250"),
        BreakerSpec("ACB", 1600.0, 4, 85.0, "TM", "ABB", "E2.2N1600"),
        BreakerSpec("ACB", 2000.0, 4, 85.0, "TM", "ABB", "E2.2N2000")
    )

    // Motor Katalogları
    data class MotorSpec(
        val power: Double, // kW
        val voltage: Int,
        val poles: Int,
        val rpm: Int,
        val efficiency: Double,
        val powerFactor: Double,
        val current: Double,
        val startingCurrent: Double,
        val brand: String = "Gamak",
        val model: String = "",
        val mountingType: String = "B3"
    )

    val MOTORS = listOf(
        // 0.75 - 7.5 kW Motorlar
        MotorSpec(0.75, 400, 4, 1410, 0.75, 0.75, 1.9, 11.4, model = "AKM2E-71M-4"),
        MotorSpec(1.1, 400, 4, 1420, 0.78, 0.77, 2.6, 15.6, model = "AKM2E-80M-4"),
        MotorSpec(1.5, 400, 4, 1425, 0.80, 0.79, 3.4, 20.4, model = "AKM2E-90S-4"),
        MotorSpec(2.2, 400, 4, 1440, 0.81, 0.80, 4.8, 28.8, model = "AKM2E-90L-4"),
        MotorSpec(3.0, 400, 4, 1445, 0.83, 0.81, 6.3, 37.8, model = "AKM2E-100L-4"),
        MotorSpec(4.0, 400, 4, 1450, 0.84, 0.82, 8.2, 49.2, model = "AKM2E-112M-4"),
        MotorSpec(5.5, 400, 4, 1460, 0.86, 0.83, 11.0, 66.0, model = "AKM2E-132S-4"),
        MotorSpec(7.5, 400, 4, 1465, 0.87, 0.84, 14.8, 88.8, model = "AKM2E-132M-4"),

        // 11 - 37 kW Motorlar
        MotorSpec(11.0, 400, 4, 1470, 0.88, 0.85, 21.5, 129.0, model = "AKM2E-160M-4"),
        MotorSpec(15.0, 400, 4, 1470, 0.89, 0.86, 28.5, 171.0, model = "AKM2E-160L-4"),
        MotorSpec(18.5, 400, 4, 1475, 0.90, 0.86, 34.5, 207.0, model = "AKM2E-180M-4"),
        MotorSpec(22.0, 400, 4, 1475, 0.90, 0.87, 40.5, 243.0, model = "AKM2E-180L-4"),
        MotorSpec(30.0, 400, 4, 1480, 0.91, 0.87, 54.5, 327.0, model = "AKM2E-200L-4"),
        MotorSpec(37.0, 400, 4, 1485, 0.92, 0.88, 66.0, 396.0, model = "AKM2E-225S-4"),

        // 45 - 110 kW Motorlar
        MotorSpec(45.0, 400, 4, 1485, 0.92, 0.88, 80.0, 480.0, model = "AKM2E-225M-4"),
        MotorSpec(55.0, 400, 4, 1485, 0.93, 0.89, 96.5, 579.0, model = "AKM2E-250M-4"),
        MotorSpec(75.0, 400, 4, 1490, 0.93, 0.89, 130.0, 780.0, model = "AKM2E-280S-4"),
        MotorSpec(90.0, 400, 4, 1490, 0.94, 0.90, 154.0, 924.0, model = "AKM2E-280M-4"),
        MotorSpec(110.0, 400, 4, 1490, 0.94, 0.90, 187.0, 1122.0, model = "AKM2E-315S-4")
    )

    // Kompanzasyon Kondansatörleri
    data class CapacitorSpec(
        val power: Double, // kVAR
        val voltage: Int,
        val steps: Int = 1,
        val brand: String = "Entes",
        val model: String = "",
        val type: String = "Fixed" // Fixed, Automatic
    )

    val CAPACITORS = listOf(
        // Sabit Kondansatörler
        CapacitorSpec(5.0, 400, 1, model = "ENT-KNK-5"),
        CapacitorSpec(7.5, 400, 1, model = "ENT-KNK-7.5"),
        CapacitorSpec(10.0, 400, 1, model = "ENT-KNK-10"),
        CapacitorSpec(12.5, 400, 1, model = "ENT-KNK-12.5"),
        CapacitorSpec(15.0, 400, 1, model = "ENT-KNK-15"),
        CapacitorSpec(20.0, 400, 1, model = "ENT-KNK-20"),
        CapacitorSpec(25.0, 400, 1, model = "ENT-KNK-25"),
        CapacitorSpec(30.0, 400, 1, model = "ENT-KNK-30"),

        // Otomatik Kompanzasyon Panoları
        CapacitorSpec(25.0, 400, 5, model = "ENT-RPR-25/5", type = "Automatic"),
        CapacitorSpec(50.0, 400, 10, model = "ENT-RPR-50/10", type = "Automatic"),
        CapacitorSpec(75.0, 400, 15, model = "ENT-RPR-75/15", type = "Automatic"),
        CapacitorSpec(100.0, 400, 20, model = "ENT-RPR-100/20", type = "Automatic"),
        CapacitorSpec(150.0, 400, 30, model = "ENT-RPR-150/30", type = "Automatic"),
        CapacitorSpec(200.0, 400, 40, model = "ENT-RPR-200/40", type = "Automatic")
    )

    // Trafolar
    data class TransformerSpec(
        val power: Double, // kVA
        val primaryVoltage: Int,
        val secondaryVoltage: Int,
        val connectionType: String, // Dyn11, Yyn0
        val efficiency: Double,
        val impedance: Double,
        val brand: String = "Emtaş",
        val model: String = ""
    )

    val TRANSFORMERS = listOf(
        TransformerSpec(50.0, 31500, 400, "Dyn11", 0.97, 4.0, model = "EMTAS-50-Dyn11"),
        TransformerSpec(100.0, 31500, 400, "Dyn11", 0.97, 4.0, model = "EMTAS-100-Dyn11"),
        TransformerSpec(160.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-160-Dyn11"),
        TransformerSpec(250.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-250-Dyn11"),
        TransformerSpec(400.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-400-Dyn11"),
        TransformerSpec(630.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-630-Dyn11"),
        TransformerSpec(1000.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-1000-Dyn11"),
        TransformerSpec(1600.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-1600-Dyn11"),
        TransformerSpec(2000.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-2000-Dyn11"),
        TransformerSpec(2500.0, 31500, 400, "Dyn11", 0.98, 4.0, model = "EMTAS-2500-Dyn11")
    )

    // Aydınlatma Armatürleri
    data class LuminaireSpec(
        val type: String,
        val power: Double, // W
        val flux: Double, // lumen
        val efficiency: Double,
        val colorTemp: Int, // K
        val cri: Int,
        val brand: String = "Philips",
        val model: String = ""
    )

    val LUMINAIRES = listOf(
        // LED Panel Armatürler
        LuminaireSpec("LED Panel", 36.0, 3600.0, 0.90, 4000, 80, model = "CoreLine Panel 600x600 36W"),
        LuminaireSpec("LED Panel", 40.0, 4000.0, 0.90, 4000, 80, model = "CoreLine Panel 600x600 40W"),
        LuminaireSpec("LED Panel", 50.0, 5000.0, 0.90, 4000, 80, model = "CoreLine Panel 1200x300 50W"),

        // LED Downlight
        LuminaireSpec("LED Downlight", 15.0, 1500.0, 0.85, 4000, 80, model = "DN135B LED15"),
        LuminaireSpec("LED Downlight", 20.0, 2000.0, 0.85, 4000, 80, model = "DN135B LED20"),

        // LED Tüp
        LuminaireSpec("LED Tüp", 18.0, 1800.0, 0.90, 6500, 80, model = "CorePro LEDtube 1200mm 18W"),
        LuminaireSpec("LED Tüp", 20.0, 2000.0, 0.90, 6500, 80, model = "CorePro LEDtube 1500mm 20W"),

        // Proyektör
        LuminaireSpec("LED Projektör", 50.0, 6000.0, 0.85, 4000, 70, model = "BVP150 LED50"),
        LuminaireSpec("LED Projektör", 100.0, 12000.0, 0.85, 4000, 70, model = "BVP150 LED100"),
        LuminaireSpec("LED Projektör", 150.0, 18000.0, 0.85, 4000, 70, model = "BVP150 LED150"),
        LuminaireSpec("LED Projektör", 200.0, 24000.0, 0.85, 4000, 70, model = "BVP150 LED200")
    )

    // Kaçak Akım Röleleri (RCD)
    data class RCDSpec(
        val ratedCurrent: Double,
        val sensitivity: Int, // mA
        val poles: Int,
        val type: String, // AC, A
        val brand: String = "ABB",
        val model: String = ""
    )

    val RCDS = listOf(
        RCDSpec(25.0, 30, 2, "AC", model = "F202 AC-25/0.03"),
        RCDSpec(40.0, 30, 2, "AC", model = "F202 AC-40/0.03"),
        RCDSpec(63.0, 30, 2, "AC", model = "F202 AC-63/0.03"),
        RCDSpec(25.0, 30, 4, "AC", model = "F204 AC-25/0.03"),
        RCDSpec(40.0, 30, 4, "AC", model = "F204 AC-40/0.03"),
        RCDSpec(63.0, 30, 4, "AC", model = "F204 AC-63/0.03"),
        RCDSpec(80.0, 30, 4, "AC", model = "F204 AC-80/0.03"),
        RCDSpec(100.0, 30, 4, "AC", model = "F204 AC-100/0.03"),
        RCDSpec(125.0, 300, 4, "AC", model = "F204 AC-125/0.3")
    )
}

