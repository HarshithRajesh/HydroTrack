package com.example.hydrotrack

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // 1. Declare UI variables
    lateinit var progressBar: ProgressBar
    lateinit var tvProgress: TextView
    lateinit var btnAddSmall: Button
    lateinit var btnAddLarge: Button
    lateinit var btnSimulateReminder: Button

    // 2. Logic variables
    var currentIntake = 0
    val dailyGoal = 2000 // Goal is 2000ml (2 Liters)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 3. Link XML to Code
        progressBar = findViewById(R.id.progressBar)
        tvProgress = findViewById(R.id.tvProgress)
        btnAddSmall = findViewById(R.id.btnAddSmall)
        btnAddLarge = findViewById(R.id.btnAddLarge)
        btnSimulateReminder = findViewById(R.id.btnSimulateReminder)

        // 4. Button Listeners
        btnAddSmall.setOnClickListener {
            addWater(250)
        }

        btnAddLarge.setOnClickListener {
            addWater(500)
        }

        btnSimulateReminder.setOnClickListener {
            // Simulate the "Smart" feature
            Toast.makeText(this, "🔔 Reminder: You haven't drunk water in 2 hours!", Toast.LENGTH_LONG).show()
        }
    }

    // 5. Function to add water and animate
    fun addWater(amount: Int) {
        // Update math
        currentIntake += amount

        // Calculate percentage (e.g., 500 / 2000 = 25%)
        var percentage = (currentIntake * 100) / dailyGoal

        // Cap it at 100% so it doesn't break UI
        if (percentage > 100) percentage = 100

        // Update Text
        tvProgress.text = "$percentage%"

        // Animate the Progress Bar (Smooth movement)
        // It goes from current progress -> new percentage
        val animation = ObjectAnimator.ofInt(progressBar, "progress", progressBar.progress, percentage)
        animation.duration = 1000 // 1 second smoothness
        animation.interpolator = DecelerateInterpolator()
        animation.start()

        // Check if goal reached
        if (currentIntake >= dailyGoal) {
            Toast.makeText(this, "🎉 Daily Goal Reached! Great job!", Toast.LENGTH_SHORT).show()
            tvProgress.setTextColor(resources.getColor(android.R.color.holo_green_dark))
        }
    }
}