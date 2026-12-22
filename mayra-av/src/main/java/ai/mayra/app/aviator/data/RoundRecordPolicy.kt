package ai.mayra.app.aviator.data

/**
 * Single source of truth for accepting and retaining round records.
 * Values outside the UI's supported range are rejected rather than silently
 * entering descriptive statistics.
 */
object RoundRecordPolicy {
    const val MIN_MULTIPLIER = 1.0
    const val MAX_MULTIPLIER = 1_000_000.0
    const val MAX_RECORDS = 2_000

    fun parseMultiplier(input: String): Double? {
        val trimmed = input.trim()
        val numeric = if (trimmed.endsWith("x", ignoreCase = true)) {
            trimmed.dropLast(1).trim()
        } else {
            trimmed
        }
        val value = numeric.toDoubleOrNull() ?: return null
        return value.takeIf {
            it.isFinite() && it in MIN_MULTIPLIER..MAX_MULTIPLIER
        }
    }

    /** True only for a completed-round record inside the app's accepted data bounds. */
    fun isValid(record: RoundRecord): Boolean =
        record.multiplier.isFinite() &&
            record.multiplier in MIN_MULTIPLIER..MAX_MULTIPLIER &&
            record.recordedAtMillis > 0L

    /** Returns valid records newest-first, with a hard storage limit. */
    fun normalize(records: List<RoundRecord>): List<RoundRecord> =
        records.asSequence()
            .filter(::isValid)
            .sortedByDescending { it.recordedAtMillis }
            .take(MAX_RECORDS)
            .toList()
}
