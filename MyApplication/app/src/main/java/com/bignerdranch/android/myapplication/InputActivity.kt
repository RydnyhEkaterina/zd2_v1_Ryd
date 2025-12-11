package com.bignerdranch.android.myapplication

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.*

class InputActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        val prefs = getSharedPreferences("StepPrefs", MODE_PRIVATE)
        val db = AppDatabase.getDatabase(this)

        val userName = prefs.getString("user_name", "Пользователь")
        findViewById<TextView>(R.id.tvWelcome).text = "Привет, $userName!"

        val etSteps = findViewById<EditText>(R.id.etSteps)
        val etDistance = findViewById<EditText>(R.id.etDistance)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnList = findViewById<Button>(R.id.btnList)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnSave.setOnClickListener {
            val stepsText = etSteps.text.toString()
            val distanceText = etDistance.text.toString()

            if (stepsText.isEmpty()) {
                Toast.makeText(this, "Введите шаги", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val steps = stepsText.toIntOrNull() ?: 0
            val distance = distanceText.toIntOrNull() ?: 0

            if (steps <= 0) {
                Toast.makeText(this, "Шаги > 0", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Сохраняем в Room
            val date = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date())
            val record = StepRecord(date = date, steps = steps, distance = distance)

            db.stepDao().insert(record)

            Toast.makeText(this, "Сохранено!", Toast.LENGTH_SHORT).show()
            etSteps.text.clear()
            etDistance.text.clear()
        }

        btnList.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }

        btnLogout.setOnClickListener {
            prefs.edit().putBoolean("is_logged", false).apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}