package de.eisner.secretdiary

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import de.eisner.secretdiary.databinding.ActivityMainBinding
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import java.util.Locale
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class MainActivity : AppCompatActivity() {

    private companion object {
        const val PREFERENCES_NAME = "PREF_DIARY"
        const val PREFERENCES_KEY = "KEY_DIARY_TEXT"
    }

    private val binding: ActivityMainBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }
    private val sharedPreferences: SharedPreferences by lazy {
        getSharedPreferences(PREFERENCES_NAME, MODE_PRIVATE)
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.tvDiary.text = sharedPreferences.getString(PREFERENCES_KEY, "").orEmpty()

        binding.btnSave.setOnClickListener { saveEntry() }
        binding.btnUndo.setOnClickListener { showUndoDialog() }
    }


    private fun saveEntry() {
        val input = binding.etNewWriting.text.toString()

        if (input.isBlank()) {
            Toast.makeText(this, "Empty or blank input cannot be saved", Toast.LENGTH_SHORT).show()
            return
        }

        val newEntry = getString(R.string.writing_entry_format, getFormattedTimestamp(), input)
        val currentText = binding.tvDiary.text.toString()
        val updatedText = if (currentText.isBlank()) newEntry else "$newEntry\n\n$currentText"

        binding.tvDiary.text = updatedText
        saveToPrefs(updatedText)

        binding.etNewWriting.text.clear()
    }

    private fun showUndoDialog() {
        AlertDialog.Builder(this).apply {
            setTitle("Remove last note")
            setMessage("Do you really want to remove the last writing? This operation cannot be undone!")
            setNegativeButton("No", null)
            setPositiveButton("Yes", { _, _ -> undoLastEntry() })
            show()
        }
    }

    private fun undoLastEntry() {
        val currentText = binding.tvDiary.text.toString()

        if (currentText.isNotBlank()) {
            val remainingEntries = currentText.split("\n\n").drop(1)
            val updatedText = remainingEntries.joinToString("\n\n")

            binding.tvDiary.text = updatedText
            saveToPrefs(updatedText)
        }
    }

    private fun saveToPrefs(text: String) {
        sharedPreferences.edit() {
            putString(PREFERENCES_KEY, text)
        }
    }

    @OptIn(ExperimentalTime::class)
    private fun getFormattedTimestamp(): String {
        val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
        return String.format(
            Locale.getDefault(),
            "%04d-%02d-%02d %02d:%02d:%02d",
            now.year, now.monthNumber, now.dayOfMonth,
            now.hour, now.minute, now.second
        )
    }
}