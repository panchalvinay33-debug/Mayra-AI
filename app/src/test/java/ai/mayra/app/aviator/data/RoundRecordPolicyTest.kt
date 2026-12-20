package ai.mayra.app.aviator.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Test

class RoundRecordPolicyTest {
    @Test
    fun parsesValidMultipliersWithOptionalSuffixAndWhitespace() {
        assertEquals(2.35, RoundRecordPolicy.parseMultiplier(" 2.35x ")!!, 0.0)
        assertEquals(1.0, RoundRecordPolicy.parseMultiplier("1")!!, 0.0)
        assertEquals(1_000_000.0, RoundRecordPolicy.parseMultiplier("1000000X")!!, 0.0)
    }

    @Test
    fun rejectsMalformedNonFiniteAndOutOfRangeValues() {
        listOf("", "x", "0.99", "1000000.01", "NaN", "Infinity", "-2", "2.3xx", "1,5")
            .forEach { assertNull("Should reject '$it'", RoundRecordPolicy.parseMultiplier(it)) }
    }

    @Test
    fun normalizeFiltersInvalidRecordsSortsNewestFirstAndCapsHistory() {
        val valid = (1..(RoundRecordPolicy.MAX_RECORDS + 3)).map { index ->
            RoundRecord(multiplier = 1.0 + (index % 10), recordedAtMillis = index.toLong())
        }
        val mixed = valid + listOf(
            RoundRecord(Double.NaN, 50_000L),
            RoundRecord(2.0, 0L),
            RoundRecord(0.5, 50_001L),
            RoundRecord(Double.POSITIVE_INFINITY, 50_002L)
        )

        val normalized = RoundRecordPolicy.normalize(mixed)

        assertEquals(RoundRecordPolicy.MAX_RECORDS, normalized.size)
        assertEquals(RoundRecordPolicy.MAX_RECORDS + 3L, normalized.first().recordedAtMillis)
        assertEquals(4L, normalized.last().recordedAtMillis)
        assertNotNull(normalized.first())
        assertEquals(true, normalized.zipWithNext().all { (newer, older) ->
            newer.recordedAtMillis >= older.recordedAtMillis
        })
    }

    @Test
    fun doesNotCollapseDistinctRoundsWithSameTimestamp() {
        val records = listOf(
            RoundRecord(1.5, 100L),
            RoundRecord(2.5, 100L)
        )
        assertEquals(2, RoundRecordPolicy.normalize(records).size)
    }
}
