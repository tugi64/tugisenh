package com.tugis.tugisenf.utils

import com.tugis.tugisenf.data.model.CableType
import com.tugis.tugisenf.data.model.InstallationType
import com.tugis.tugisenf.data.model.PhaseType
import com.tugis.tugisenf.utils.ElectricalCalculator
import org.junit.Assert.*
import org.junit.Test

class ElectricalCalculatorUnitTest {

    @Test
    fun cableCalculation_basicCase_returnsNonNullResult() {
        val result = ElectricalCalculator.calculateCableCrossSection(
            power = 3000.0,
            length = 30.0,
            voltage = 230.0,
            powerFactor = 0.85,
            phaseType = PhaseType.SINGLE_PHASE,
            cableType = CableType.NYM,
            installationType = InstallationType.IN_CONDUIT,
            ambientTemp = 30.0
        )

        assertNotNull(result)
        assertTrue(result.recommendedCrossSection.value > 0)
        assertTrue(result.maxCurrent > 0)
    }

    @Test
    fun cableCalculation_zeroLength_throwsOrError() {
        val result = ElectricalCalculator.calculateCableCrossSection(
            power = 1000.0,
            length = 0.0,
            voltage = 230.0,
            powerFactor = 0.9,
            phaseType = PhaseType.SINGLE_PHASE,
            cableType = CableType.NYM,
            installationType = InstallationType.IN_AIR,
            ambientTemp = 25.0
        )

        // If implementation returns something, ensure it's marked unacceptable
        assertNotNull(result)
        assertFalse(result.isAcceptable)
    }
}

