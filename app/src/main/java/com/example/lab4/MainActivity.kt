package com.example.lab4

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Объявляем SharedPreferences
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализируем (имя файла "user_prefs" — любое на ваш выбор)
        prefs = getSharedPreferences("user_prefs", MODE_PRIVATE)

        val registrationButton = findViewById<Button>(R.id.btn_registration)
        val textPhoneNumber = findViewById<EditText>(R.id.et_phone)
        val textName = findViewById<EditText>(R.id.et_name)
        val textSurname = findViewById<EditText>(R.id.et_surname)

        // 🔁 Восстанавливаем данные, если они уже есть
        val savedPhone = prefs.getString("phone", "")
        if (!savedPhone.isNullOrBlank()) {
            textPhoneNumber.setText(savedPhone)
            textName.setText(prefs.getString("name", ""))
            textSurname.setText(prefs.getString("surname", ""))
            registrationButton.text = "Log in"
        }

        registrationButton.setOnClickListener {
            val phone = textPhoneNumber.text.toString().trim()
            val name = textName.text.toString().trim()
            val surname = textSurname.text.toString().trim()

            if (phone.isEmpty() || name.isEmpty() || surname.isEmpty()) {
                Toast.makeText(this, "Введите все данные", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 💾 Сохраняем данные
            prefs.edit()
                .putString("phone", phone)
                .putString("name", name)
                .putString("surname", surname)
                .apply() // apply() — асинхронно, commit() — синхронно

            val clientData = generateClientData(phone, name, surname)
            val intent = Intent(this, DataShowActivity::class.java)
            intent.putExtra("KEY_CLIENT", clientData)
            startActivity(intent)
        }
    }

    private fun generateClientData(
        phoneNumber: String,
        name: String,
        surname: String
    ): TaxiClientInfoDto {
        return TaxiClientInfoDto(phoneNumber, name, surname)
    }
}
