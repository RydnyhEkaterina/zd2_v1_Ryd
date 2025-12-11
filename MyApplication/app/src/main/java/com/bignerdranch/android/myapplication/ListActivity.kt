package com.bignerdranch.android.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val listView = findViewById<ListView>(R.id.listView)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val db = AppDatabase.getDatabase(this)

        fun loadRecords() {
            val records = db.stepDao().getAll()

            val displayList = records.map { record ->
                "${record.date}: ${record.steps} шагов, ${record.distance}м"
            }

            val adapter = ArrayAdapter(this,
                android.R.layout.simple_list_item_1,
                displayList)
            listView.adapter = adapter
        }

        loadRecords()

        btnBack.setOnClickListener {
            finish()
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val records = db.stepDao().getAll()
            if (position < records.size) {
                val record = records[position]
                Toast.makeText(this,
                    "ID: ${record.id}, Шаги: ${record.steps}",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}