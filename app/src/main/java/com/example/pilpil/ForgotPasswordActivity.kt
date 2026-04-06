package com.example.pilpil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val etEmailForgot = findViewById<EditText>(R.id.etEmailForgot)
        val btnResetPassword = findViewById<Button>(R.id.btnResetPassword)
        val tvBackLogin = findViewById<TextView>(R.id.tvBackLogin)

        btnResetPassword.setOnClickListener {
            val email = etEmailForgot.text.toString().trim()

            if (email.isEmpty()) {
                etEmailForgot.error = "Email wajib diisi"
                etEmailForgot.requestFocus()
            } else {
                Toast.makeText(this, "Link reset password dikirim", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

        tvBackLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}