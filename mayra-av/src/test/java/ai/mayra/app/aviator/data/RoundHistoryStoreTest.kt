package ai.mayra.app.aviator.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RoundHistoryStoreTest {
    @Test
    fun savedHistorySurvivesStoreRecreationAndLoadsNewestFirst() {
        val preferences = FakeRoundHistoryPreferences()
        val firstStore = RoundHistoryStore(preferences)
        val input = listOf(
            RoundRecord(2.35, 100L),
            RoundRecord(1.25, 300L),
            RoundRecord(8.0, 200L)
        )

        firstStore.save(input)
        val restored = RoundHistoryStore(preferences).load()

        assertEquals(listOf(1.25, 8.0, 2.35), restored.map { it.multiplier })
        assertEquals(listOf(300L, 200L, 100L), restored.map { it.recordedAtMillis })
        assertEquals(setOf("records_v1"), preferences.keys())
    }

    @Test
    fun loadSkipsMalformedAndInvalidEntriesWithoutDroppingValidHistory() {
        val preferences = FakeRoundHistoryPreferences().apply {
            putString(
                "records_v1",
                """[{"multiplier":2.5,"recordedAtMillis":20},{"multiplier":"bad","recordedAtMillis":30},null,{"multiplier":0.5,"recordedAtMillis":40},{"multiplier":3.5,"recordedAtMillis":10}]"""
            )
        }

        val restored = RoundHistoryStore(preferences).load()

        assertEquals(listOf(2.5, 3.5), restored.map { it.multiplier })
        assertEquals(listOf(20L, 10L), restored.map { it.recordedAtMillis })
    }

    @Test
    fun loadRejectsStringEncodedAndFractionalPersistedFields() {
        val preferences = FakeRoundHistoryPreferences().apply {
            putString(
                "records_v1",
                """[
                    {"multiplier":"2.5","recordedAtMillis":20},
                    {"multiplier":2.5,"recordedAtMillis":"30"},
                    {"multiplier":3.5,"recordedAtMillis":40},
                    {"multiplier":4.5,"recordedAtMillis":50.5},
                    {"multiplier":5.5,"recordedAtMillis":9223372036854775807}
                ]"""
            )
        }

        val restored = RoundHistoryStore(preferences).load()

        assertEquals(listOf(3.5), restored.map { it.multiplier })
        assertEquals(listOf(40L), restored.map { it.recordedAtMillis })
    }

    @Test
    fun malformedJsonReturnsEmptyHistoryWithoutThrowing() {
        val preferences = FakeRoundHistoryPreferences().apply {
            putString("records_v1", "{not-json")
        }

        assertTrue(RoundHistoryStore(preferences).load().isEmpty())
    }

    @Test
    fun saveAppliesValidationOrderingAndMaximumRecordLimit() {
        val preferences = FakeRoundHistoryPreferences()
        val input = (1..(RoundHistoryStore.MAX_RECORDS + 2)).map { index ->
            RoundRecord(1.0 + (index % 5), index.toLong())
        } + RoundRecord(Double.NaN, 99_999L) + RoundRecord(2.0, 0L)

        RoundHistoryStore(preferences).save(input)
        val restored = RoundHistoryStore(preferences).load()

        assertEquals(RoundHistoryStore.MAX_RECORDS, restored.size)
        assertEquals((RoundHistoryStore.MAX_RECORDS + 2).toLong(), restored.first().recordedAtMillis)
        assertEquals(3L, restored.last().recordedAtMillis)
        assertEquals(setOf("records_v1"), preferences.keys())
    }

    private class FakeRoundHistoryPreferences : RoundHistoryPreferences {
        private val stored = mutableMapOf<String, String>()

        override fun getString(key: String): String? = stored[key]

        override fun putString(key: String, value: String) {
            stored[key] = value
        }

        fun keys(): Set<String> = stored.keys.toSet()
    }
}
