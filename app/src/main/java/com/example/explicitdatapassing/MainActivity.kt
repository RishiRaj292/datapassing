package com.example.explicitdatapassing

import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var nameEt = findViewById<EditText>(R.id.name)
        var emailEt = findViewById<EditText>(R.id.email)
        var phoneEt = findViewById<EditText>(R.id.phone)
        var sendBtn = findViewById<Button>(R.id.sendBtn)

        sendBtn.setOnClickListener {
            val name = nameEt.text.toString()
            val email = emailEt.text.toString()
            val phone = phoneEt.text.toString()

            val intent = Intent(this, SecondActivity::class.java)

            intent.putExtra("Name", name)
            intent.putExtra("Email", email)
            intent.putExtra("Phone", phone)

            startActivity(intent)

        }
    }
}