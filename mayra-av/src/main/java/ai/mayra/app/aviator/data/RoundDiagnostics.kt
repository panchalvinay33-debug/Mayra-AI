package ai.mayra.app.aviator.data

import kotlin.math.ln

/**
 * Describes historical shape and possible sample anomalies.
 * These values are diagnostics, not a forecast of the next independent round.
 */
data class RoundDiagnostics(
    val sampleCount: Int,
    val latestMultiplier: Double?,
    val last20AtLeastTwoXPercent: Double?,
    val last50AtLeastTwoXPercent: Double?,
    val currentBelowTwoXStreak: Int,
    val longestBelowTwoXStreak: Int,
    val lagOneCorrelation: Double?,
    val bucketEntropyBits: Double?,
    val runsAboveBelowTwoX: Int
)

object RoundDiagnosticsAnalyzer {
    fun analyze(newestFirst: List<RoundRecord>): RoundDiagnostics {
        val chronological = newestFirst.filter(RoundRecordPolicy::isValid).asReversed()
        if (chronological.isEmpty()) {
            return RoundDiagnostics(0, null, null, null, 0, 0, null, null, 0)
        }
        val values = chronological.map { it.multiplier }
        fun frequencyLast(count: Int): Double? {
            if (values.isEmpty()) return null
            val sample = values.takeLast(count)
            return sample.count { it >= 2.0 } * 100.0 / sample.size
        }

        var currentStreak = 0
        for (value in values.asReversed()) {
            if (value < 2.0) currentStreak++ else break
        }
        var longest = 0
        var streak = 0
        values.forEach { value ->
            if (value < 2.0) {
                streak++
                if (streak > longest) longest = streak
            } else {
                streak = 0
            }
        }

        val pairs = values.zipWithNext()
        val correlation = if (pairs.size < 3) null else {
            val leftMean = pairs.map { it.first }.average()
            val rightMean = pairs.map { it.second }.average()
            val covariance = pairs.sumOf { (left, right) -> (left - leftMean) * (right - rightMean) }
            val leftVariance = pairs.sumOf { (left, _) -> (left - leftMean) * (left - leftMean) }
            val rightVariance = pairs.sumOf { (_, right) -> (right - rightMean) * (right - rightMean) }
            val denominator = kotlin.math.sqrt(leftVariance * rightVariance)
            if (denominator <= 0.0) null else (covariance / denominator).coerceIn(-1.0, 1.0)
        }

        val buckets = intArrayOf(0, 0, 0, 0, 0)
        values.forEach { value ->
            val index = when {
                value < 1.5 -> 0
                value < 2.0 -> 1
                value < 3.0 -> 2
                value < 10.0 -> 3
                else -> 4
            }
            buckets[index]++
        }
        val entropy = buckets.filter { it > 0 }.sumOf { count ->
            val p = count.toDouble() / values.size
            -p * (ln(p) / ln(2.0))
        }
        val runs = values.map { it >= 2.0 }.zipWithNext().count { (a, b) -> a != b } + 1

        return RoundDiagnostics(
            sampleCount = values.size,
            latestMultiplier = values.last(),
            last20AtLeastTwoXPercent = frequencyLast(20),
            last50AtLeastTwoXPercent = frequencyLast(50),
            currentBelowTwoXStreak = currentStreak,
            longestBelowTwoXStreak = longest,
            lagOneCorrelation = correlation,
            bucketEntropyBits = entropy,
            runsAboveBelowTwoX = runs
        )
    }
}
