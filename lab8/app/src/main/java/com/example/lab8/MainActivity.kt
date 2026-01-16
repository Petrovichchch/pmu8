package com.example.lab8

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {


    private val CALL_PHONE_PERMISSION_CODE = 100
    private val READ_CONTACTS_PERMISSION_CODE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        supportActionBar?.hide()


        findViewById<Button>(R.id.btnGoToSecond).setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        findViewById<Button>(R.id.btnGoToLifecycle).setOnClickListener {
            startActivity(Intent(this, LifecycleActivity::class.java))
        }


        findViewById<Button>(R.id.btnCallPhone).setOnClickListener {
            checkPermission(
                Manifest.permission.CALL_PHONE,
                CALL_PHONE_PERMISSION_CODE
            )
        }


        findViewById<Button>(R.id.btnReadContacts).setOnClickListener {
            checkPermission(
                Manifest.permission.READ_CONTACTS,
                READ_CONTACTS_PERMISSION_CODE
            )
        }
    }


    private fun checkPermission(permission: String, requestCode: Int) {
        if (ContextCompat.checkSelfPermission(this, permission) ==
            PackageManager.PERMISSION_DENIED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(permission),
                requestCode
            )
        } else {

            when (requestCode) {
                CALL_PHONE_PERMISSION_CODE -> makePhoneCall()
                READ_CONTACTS_PERMISSION_CODE -> readContacts()
            }
        }
    }


    private fun makePhoneCall() {
        try {
            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse("tel:123456789")
            startActivity(intent)
        } catch (e: SecurityException) {
            Toast.makeText(this, "Нет разрешения!", Toast.LENGTH_SHORT).show()
        }
    }


    private fun readContacts() {
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("content://contacts/people/")
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Ошибка: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }


    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        when (requestCode) {
            CALL_PHONE_PERMISSION_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] ==
                    PackageManager.PERMISSION_GRANTED
                ) {
                    makePhoneCall()
                } else {
                    Toast.makeText(
                        this,
                        "Разрешение на звонок отклонено",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            READ_CONTACTS_PERMISSION_CODE -> {
                if (grantResults.isNotEmpty() && grantResults[0] ==
                    PackageManager.PERMISSION_GRANTED
                ) {
                    readContacts()
                } else {
                    Toast.makeText(
                        this,
                        "Разрешение на контакты отклонено",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}