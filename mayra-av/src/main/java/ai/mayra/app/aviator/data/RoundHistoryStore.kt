package ai.mayra.app.aviator.data

import android.content.Context
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

class RoundHistoryStore private constructor(
    private val preferences: RoundHistoryPreferences
) {
    constructor(context: Context) : this(AndroidRoundHistoryPreferences(context))

    internal constructor(preferences: RoundHistoryPreferences, testSeam: Unit = Unit) : this(preferences)

    fun load(): List<RoundRecord> {
        val raw = preferences.getString(KEY_RECORDS) ?: return emptyList()
        return runCatching {
            val json = JSONArray(raw)
            val decoded = buildList {
                for (index in 0 until json.length()) {
                    val item = json.optJSONObject(index) ?: continue
                    val multiplierValue = item.opt("multiplier") as? Number ?: continue
                    val timestampValue = item.opt("recordedAtMillis") as? Number ?: continue
                    val timestampAsDouble = timestampValue.toDouble()
                    if (!timestampAsDouble.isFinite() ||
                        timestampAsDouble <= 0.0 ||
                        timestampAsDouble >= Long.MAX_VALUE.toDouble() ||
                        timestampAsDouble % 1.0 != 0.0
                    ) {
                        continue
                    }
                    add(RoundRecord(multiplierValue.toDouble(), timestampValue.toLong()))
                }
            }
            RoundRecordPolicy.normalize(decoded)
        }.getOrDefault(emptyList())
    }

    fun save(records: List<RoundRecord>) {
        val json = JSONArray()
        RoundRecordPolicy.normalize(records).forEach { record ->
            json.put(
                JSONObject()
                    .put("multiplier", record.multiplier)
                    .put("recordedAtMillis", record.recordedAtMillis)
            )
        }
        preferences.putString(KEY_RECORDS, json.toString())
    }

    companion object {
        const val MAX_RECORDS = RoundRecordPolicy.MAX_RECORDS
        private const val KEY_RECORDS = "records_v1"
    }
}

internal interface RoundHistoryPreferences {
    fun getString(key: String): String?
    fun putString(key: String, value: String)
}

private class AndroidRoundHistoryPreferences(context: Context) : RoundHistoryPreferences {
    private val preferences = context.getSharedPreferences("aviator_round_history", Context.MODE_PRIVATE)

    override fun getString(key: String): String? = preferences.getString(key, null)

    override fun putString(key: String, value: String) {
        preferences.edit().putString(key, value).apply()
    }
}
