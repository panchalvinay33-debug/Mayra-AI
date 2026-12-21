package ai.mayra.app.aviator.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RoundDiagnosticsAnalyzerTest {
    @Test
    fun emptyHistoryHasNoDiagnostics() {
        val result = RoundDiagnosticsAnalyzer.analyze(emptyList())
        assertEquals(0, result.sampleCount)
        assertNull(result.latestMultiplier)
        assertNull(result.last20AtLeastTwoXPercent)
    }

    @Test
    fun calculatesRecentFrequencyAndLowMultiplierStreak() {
        val chronological = listOf(1.2, 2.5, 1.1, 1.4, 1.8)
        val newestFirst = chronological.mapIndexed { index, value ->
            RoundRecord(value, index.toLong() + 1)
        }.asReversed()

        val result = RoundDiagnosticsAnalyzer.analyze(newestFirst)

        assertEquals(5, result.sampleCount)
        assertEquals(1.8, result.latestMultiplier!!, 0.0001)
        assertEquals(20.0, result.last20AtLeastTwoXPercent!!, 0.0001)
        assertEquals(3, result.currentBelowTwoXStreak)
        assertEquals(3, result.longestBelowTwoXStreak)
        assertEquals(3, result.runsAboveBelowTwoX)
    }
}
