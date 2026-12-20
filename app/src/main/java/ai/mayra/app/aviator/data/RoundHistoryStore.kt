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
            val decoded = buildList {
                for (index in 0 until json.length()) {
                    val item = json.optJSONObject(index) ?: continue
                    val multiplier = item.optDouble("multiplier", Double.NaN)
                    val timestamp = item.optLong("recordedAtMillis", 0L)
                    add(RoundRecord(multiplier, timestamp))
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
        preferences.edit().putString(KEY_RECORDS, json.toString()).apply()
    }

    companion object {
        const val MAX_RECORDS = RoundRecordPolicy.MAX_RECORDS
        private const val KEY_RECORDS = "records_v1"
    }
}
