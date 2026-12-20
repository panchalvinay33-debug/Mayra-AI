package ai.mayra.app.aviator.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class RoundHistoryStore(context: Context) {
    private val preferences = context.getSharedPreferences("aviator_round_history", Context.MODE_PRIVATE)

    fun load(): List<RoundRecord> {
        val raw = preferences.getString(KEY_RECORDS, null) ?: return emptyList()
        return runCatching {
            val json = JSONArray(raw)
            buildList {
                for (index in 0 until json.length()) {
                    val item = json.getJSONObject(index)
                    val multiplier = item.optDouble("multiplier", Double.NaN)
                    val timestamp = item.optLong("recordedAtMillis", 0L)
                    if (multiplier.isFinite() && multiplier >= 1.0 && timestamp > 0L) {
                        add(RoundRecord(multiplier, timestamp))
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    fun save(records: List<RoundRecord>) {
        val json = JSONArray()
        records.take(MAX_RECORDS).forEach { record ->
            json.put(
                JSONObject()
                    .put("multiplier", record.multiplier)
                    .put("recordedAtMillis", record.recordedAtMillis)
            )
        }
        preferences.edit().putString(KEY_RECORDS, json.toString()).apply()
    }

    companion object {
        const val MAX_RECORDS = 2_000
        private const val KEY_RECORDS = "records_v1"
    }
}
