package com.example.lab8

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LifecycleActivity : AppCompatActivity() {

    private lateinit var tvLog: TextView
    private val TAG = "LifecycleActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lifecycle)

        supportActionBar?.hide()

        tvLog = findViewById(R.id.tvLifecycleLog)
        appendLog("onCreate()")

        // Добавим кнопку "Назад" для тестирования
        // (если её нет в layout)
    }

    override fun onStart() {
        super.onStart()
        appendLog("onStart()")
    }

    override fun onResume() {
        super.onResume()
        appendLog("onResume()")
    }

    override fun onPause() {
        appendLog("onPause()")
        super.onPause()
    }

    override fun onStop() {
        appendLog("onStop()")
        super.onStop()
    }

    override fun onDestroy() {
        appendLog("onDestroy()")
        super.onDestroy()
    }

    // Метод для кнопки "Назад" в layout
    fun onBackButtonClick(view: android.view.View) {
        finish() // Закрываем активити
    }

    private fun appendLog(message: String) {
        val currentText = tvLog.text.toString()
        val time = System.currentTimeMillis() % 10000
        val newEntry = "$message (t=$time)"

        // Также логируем в Logcat для отладки
        Log.d(TAG, message)

        val newText = if (currentText.isEmpty()) {
            newEntry
        } else {
            "$currentText\n$newEntry"
        }
        tvLog.text = newText
    }
}