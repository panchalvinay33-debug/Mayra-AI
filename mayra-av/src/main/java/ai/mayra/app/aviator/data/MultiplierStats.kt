package ai.mayra.app.aviator.data

data class RoundRecord(
    val multiplier: Double,
    val recordedAtMillis: Long
)

data class MultiplierStats(
    val totalRounds: Int,
    val average: Double,
    val median: Double,
    val atLeastTwoXPercent: Double,
    val atLeastFiveXPercent: Double,
    val atLeastTenXPercent: Double,
    val underOnePointFive: Int,
    val onePointFiveToTwo: Int,
    val twoToFive: Int,
    val fiveToTen: Int,
    val tenOrMore: Int
)

object MultiplierAnalyzer {
    fun analyze(records: List<RoundRecord>): MultiplierStats {
        val validRecords = records.filter(RoundRecordPolicy::isValid)
        if (validRecords.isEmpty()) {
            return MultiplierStats(0, 0.0, 0.0, 0.0, 0.0, 0.0, 0, 0, 0, 0, 0)
        }
        val values = validRecords.map { it.multiplier }.sorted()
        val count = values.size
        val median = if (count % 2 == 0) {
            (values[count / 2 - 1] + values[count / 2]) / 2.0
        } else {
            values[count / 2]
        }
        fun percentage(predicate: (Double) -> Boolean): Double =
            values.count(predicate) * 100.0 / count

        return MultiplierStats(
            totalRounds = count,
            average = values.average(),
            median = median,
            atLeastTwoXPercent = percentage { it >= 2.0 },
            atLeastFiveXPercent = percentage { it >= 5.0 },
            atLeastTenXPercent = percentage { it >= 10.0 },
            underOnePointFive = values.count { it < 1.5 },
            onePointFiveToTwo = values.count { it >= 1.5 && it < 2.0 },
            twoToFive = values.count { it >= 2.0 && it < 5.0 },
            fiveToTen = values.count { it >= 5.0 && it < 10.0 },
            tenOrMore = values.count { it >= 10.0 }
        )
    }
}
