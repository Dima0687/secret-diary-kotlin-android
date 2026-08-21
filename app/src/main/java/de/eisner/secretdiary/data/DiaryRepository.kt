package de.eisner.secretdiary.data

import android.content.Context
import android.util.Log
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import de.eisner.secretdiary.model.DiaryEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "secret_diary_store")

class DiaryRepository(private val context: Context) {
    private companion object {
        val KEY_PIN = stringPreferencesKey("user_pin")
        val KEY_ENTRIES = stringPreferencesKey("diary_entries")
    }

    val pinFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[KEY_PIN]
    }

    suspend fun savePin(pin: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_PIN] = pin
        }
    }

    val entriesFlow: Flow<List<DiaryEntry>> = context.dataStore.data.map { prefs ->
        val jsonString = prefs[KEY_ENTRIES] ?: return@map emptyList()
        deserializeEntries(jsonString)
    }

    suspend fun addEntry(entry: DiaryEntry) {
        val currentEntries = entriesFlow.first()
        val updated = listOf(entry) + currentEntries
        saveEntries(updated)
    }

    suspend fun updateEntry(updatedEntry: DiaryEntry) {
        val currentEntries = entriesFlow.first()
        val updated = currentEntries.map { existing ->
            if (existing.id == updatedEntry.id) updatedEntry else existing
        }
        saveEntries(updated)
    }

    suspend fun deleteEntry(entryId: String) {
        val currentEntries = entriesFlow.first()
        val updated = currentEntries.filterNot { it.id == entryId }
        saveEntries(updated)
    }

    private suspend fun saveEntries(entries: List<DiaryEntry>) {
        val jsonArray = JSONArray()
        entries.forEach { entry ->
            jsonArray.put(JSONObject().apply {
                put("id", entry.id)
                put("timestamp", entry.timestamp)
                put("content", entry.content)
            })
        }
        context.dataStore.edit { prefs ->
            prefs[KEY_ENTRIES] = jsonArray.toString()
        }
    }

    private fun deserializeEntries(jsonString: String): List<DiaryEntry> {
        val entries = mutableListOf<DiaryEntry>()
        try {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                entries.add(
                    DiaryEntry(
                        id = obj.getString("id"),
                        timestamp = obj.getString("timestamp"),
                        content = obj.getString("content")
                    )
                )
            }
        } catch (e: Exception) {
            Log.e("DiaryRepository", e.message.toString())
        }
        return entries
    }
}