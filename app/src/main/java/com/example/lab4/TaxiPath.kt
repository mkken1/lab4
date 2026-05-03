package com.example.lab4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TaxiPath : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_taxi_path)

        val backButton = findViewById<Button>(R.id.btn_back_taxi)
        backButton.setOnClickListener { finish() }

        //Input fields
        val streetFrom = findViewById<EditText>(R.id.et_street_from)
        val streetTo = findViewById<EditText>(R.id.et_street_to)
        val houseFrom = findViewById<EditText>(R.id.et_house_from)
        val houseTo = findViewById<EditText>(R.id.et_house_to)
        val flatFrom = findViewById<EditText>(R.id.et_flat_from)
        val flatTo = findViewById<EditText>(R.id.et_flat_to)

        val inputFieldsList = listOf(streetFrom, streetTo, houseFrom, houseTo, flatFrom, flatTo)

        val okButton = findViewById<Button>(R.id.btn_ok)
        okButton.setOnClickListener {
            if (areFieldsEmpty(inputFieldsList))
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            else {
                val pathData = arrayListOf(
                    streetFrom.text.toString(),
                    streetTo.text.toString(),
                    houseFrom.text.toString(),
                    houseTo.text.toString(),
                    flatFrom.text.toString(),
                    flatTo.text.toString()
                )

                val resultIntent = Intent().apply {
                    putStringArrayListExtra("KEY_PATH_DATA", pathData)
                }
                setResult(RESULT_OK, resultIntent)
                finish()
            }

        }
    }
    private fun areFieldsEmpty(list: List<EditText>): Boolean {
        return list.any { it.text.toString().trim().isEmpty() }
    }
}