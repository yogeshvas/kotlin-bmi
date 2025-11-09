package com.example.bmi

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class finalScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_final_screen)

        // === Find Views ===
        val bmiValueTv = findViewById<TextView>(R.id.bmiValue)
        val bmiCategoryTv = findViewById<TextView>(R.id.bmiCategory)
        val recalculateBtn = findViewById<Button>(R.id.recalculateBtn)

        // === Edge-to-edge padding ===
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // === Receive Data Safely ===
        val weight = intent.getIntExtra("weight", 0)
        val height = intent.getIntExtra("height", 0) // in cm

        if (height <= 0 || weight <= 0) {
            bmiValueTv.text = "Error"
            bmiCategoryTv.text = "Invalid input"
            bmiCategoryTv.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
            return
        }

        // === Calculate BMI ===
        val heightInMeters = height / 100.0
        val bmi = weight / (heightInMeters * heightInMeters)

        // === Display BMI ===
        bmiValueTv.text = "%.1f".format(bmi)

        // === Determine Category ===
        val (category, colorRes) = when {
            bmi < 18.5 -> "Underweight" to android.R.color.holo_orange_light
            bmi < 25 -> "Normal" to android.R.color.holo_green_light
            bmi < 30 -> "Overweight" to android.R.color.holo_orange_dark
            else -> "Obese" to android.R.color.holo_red_dark
        }

        bmiCategoryTv.text = category
        bmiCategoryTv.setTextColor(ContextCompat.getColor(this, colorRes))

        // === Recalculate Button ===
        recalculateBtn.setOnClickListener {
            finish() // Goes back to MainActivity
        }
    }
}