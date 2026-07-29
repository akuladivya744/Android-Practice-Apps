package com.example.app2

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etDob = findViewById<EditText>(R.id.etDob)

        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val spState = findViewById<Spinner>(R.id.spState)

        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val states = arrayOf(
            "Andhra Pradesh",
            "Telangana",
            "Karnataka",
            "Tamil Nadu",
            "Kerala"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            states
        )

        spState.adapter = adapter

        etDob.setOnClickListener {

            val calendar = Calendar.getInstance()

            val dialog = DatePickerDialog(
                this,
                { _, year, month, day ->
                    etDob.setText("$day/${month + 1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )

            dialog.show()
        }

        btnSubmit.setOnClickListener {

            val gender = when (rgGender.checkedRadioButtonId) {
                R.id.rbMale -> "Male"
                R.id.rbFemale -> "Female"
                else -> "Not Selected"
            }

            tvResult.text = """
Name: ${etName.text}
Password: ${etPassword.text}
Address: ${etAddress.text}
Gender: $gender
Age: ${etAge.text}
DOB: ${etDob.text}
State: ${spState.selectedItem}
            """.trimIndent()
        }
    }
}