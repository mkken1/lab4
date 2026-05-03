package com.example.lab4

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

@Suppress("DEPRECATION")
class DataShowActivity : AppCompatActivity() {

    private val pathResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val pathData = result.data?.getStringArrayListExtra("KEY_PATH_DATA")
            pathData?.let {
                val pathInfoText = "Taxi will arrive at ${it[0]}, ${it[2]}, ${it[4]} in 5 minutes and " +
                        "take you in ${it[1]}, ${it[3]}, ${it[5]}. If you are agree click Call Taxi."

                findViewById<TextView>(R.id.tv_path_info).text = pathInfoText

                findViewById<Button>(R.id.button_call_taxi).isEnabled = true
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_client_data)

        val client = intent.getSerializableExtra("KEY_CLIENT") as TaxiClientInfoDto

        findViewById<TextView>(R.id.tv_client).text = "${client.name} ${client.surname}"
        findViewById<TextView>(R.id.tv_phone).text = client.phoneNumber

        findViewById<Button>(R.id.button_call_taxi).isEnabled = false

        findViewById<Button>(R.id.button_set_path).setOnClickListener {
            val intent = Intent(this, TaxiPath::class.java)
            pathResultLauncher.launch(intent)
        }

        findViewById<Button>(R.id.button_call_taxi).setOnClickListener {
            Toast.makeText(this, "Taxi called successfully!", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.button_back_client_info).setOnClickListener {
            finish()
        }
    }
}