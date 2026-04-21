package com.example.liubychenko_36bd_comp  // тот же пакет, что и MainActivity

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    private val tag = this::class.java.simpleName  // или "ResultActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val answer = intent.getStringExtra("selected_answer") ?: "Нічого не вибрано"
        val tvResult = findViewById<TextView>(R.id.tvResult)
        tvResult.text = getString(R.string.your_answer, answer)

        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart — ВХІД")
        Toast.makeText(this, "Вхід в ResultActivity", Toast.LENGTH_LONG).show()
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, getString(R.string.toast_enter_result), Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Toast.makeText(this, getString(R.string.toast_exit_result), Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "onDestroy")
        Toast.makeText(this, "ResultActivity: onDestroy", Toast.LENGTH_LONG).show()
    }
}