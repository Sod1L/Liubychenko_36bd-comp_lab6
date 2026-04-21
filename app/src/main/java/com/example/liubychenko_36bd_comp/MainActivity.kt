package com.example.liubychenko_36bd_comp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, getString(R.string.toast_no_selection), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selectedText = when (selectedId) {
                R.id.radioJava -> getString(R.string.option_java)
                R.id.radioKotlin -> getString(R.string.option_kotlin)
                R.id.radioPython -> getString(R.string.option_python)
                R.id.radioCpp -> getString(R.string.option_cpp)
                else -> ""
            }
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("selected_answer", selectedText)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, getString(R.string.toast_enter_main), Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Toast.makeText(this, getString(R.string.toast_exit_main), Toast.LENGTH_SHORT).show()
    }
}