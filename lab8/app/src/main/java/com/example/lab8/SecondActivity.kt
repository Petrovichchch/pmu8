package com.example.lab8

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private var counter = 0
    private lateinit var tvCounter: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Убираем ActionBar
        supportActionBar?.hide()

        // Находим элементы
        tvCounter = findViewById(R.id.tvCounter)
        val btnIncrement = findViewById<Button>(R.id.btnIncrement)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Обновляем счетчик
        updateCounterText()

        // Обработчик для кнопки увеличения счетчика
        btnIncrement.setOnClickListener {
            counter++
            updateCounterText()

            // Показываем сообщение каждые 5 нажатий
            if (counter % 5 == 0) {
                Toast.makeText(this, "Уже $counter раз! 😊", Toast.LENGTH_SHORT).show()
            }
        }

        // Обработчик для кнопки "Назад"
        btnBack.setOnClickListener {
            closeActivityWithAnimation()
        }

        // Правильная обработка жеста "Назад" (современный подход)
        setupBackPressHandler()
    }

    private fun updateCounterText() {
        tvCounter.text = "Нажато раз: $counter"

        // Меняем цвет при достижении определенных значений
        when (counter) {
            in 1..4 -> tvCounter.setTextColor(getColor(android.R.color.holo_red_dark))
            in 5..9 -> tvCounter.setTextColor(getColor(android.R.color.holo_orange_dark))
            in 10..19 -> tvCounter.setTextColor(getColor(android.R.color.holo_green_dark))
            else -> tvCounter.setTextColor(getColor(android.R.color.holo_purple))
        }
    }

    private fun setupBackPressHandler() {
        // Создаем callback для обработки нажатия "Назад"
        val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                closeActivityWithAnimation()
            }
        }

        // Добавляем callback в dispatcher
        onBackPressedDispatcher.addCallback(this, onBackPressedCallback)
    }

    private fun closeActivityWithAnimation() {
        finish()
        // Анимация перехода назад
        overridePendingTransition(
            android.R.anim.slide_in_left,
            android.R.anim.slide_out_right
        )
    }
}