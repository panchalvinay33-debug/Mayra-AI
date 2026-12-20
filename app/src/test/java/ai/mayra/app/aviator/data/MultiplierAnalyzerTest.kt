package ai.mayra.app.aviator.data

import org.junit.Assert.assertEquals
import org.junit.Test

class MultiplierAnalyzerTest {
    @Test
    fun emptyHistoryReturnsZeroedStats() {
        val stats = MultiplierAnalyzer.analyze(emptyList())
        assertEquals(0, stats.totalRounds)
        assertEquals(0.0, stats.average, 0.0001)
        assertEquals(0.0, stats.median, 0.0001)
    }

    @Test
    fun computesMedianAverageAndHistoricalBuckets() {
        val records = listOf(1.2, 1.8, 2.2, 10.0).mapIndexed { index, value ->
            RoundRecord(value, index.toLong() + 1L)
        }
        val stats = MultiplierAnalyzer.analyze(records)
        assertEquals(4, stats.totalRounds)
        assertEquals(3.8, stats.average, 0.0001)
        assertEquals(2.0, stats.median, 0.0001)
        assertEquals(50.0, stats.atLeastTwoXPercent, 0.0001)
        assertEquals(25.0, stats.atLeastFiveXPercent, 0.0001)
        assertEquals(25.0, stats.atLeastTenXPercent, 0.0001)
        assertEquals(1, stats.underOnePointFive)
        assertEquals(1, stats.onePointFiveToTwo)
        assertEquals(1, stats.twoToFive)
        assertEquals(0, stats.fiveToTen)
        assertEquals(1, stats.tenOrMore)
    }
}
