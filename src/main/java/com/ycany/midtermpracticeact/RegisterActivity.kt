package com.ycany.midtermpracticeact

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class RegisterActivity : Activity() {

    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        setContentView(R.layout.activity_register)
        val editTextUsername = findViewById<EditText>(R.id.username)
        val editTextPassword = findViewById<EditText>(R.id.password)
        val editTextConfirm = findViewById<EditText>(R.id.confirm_password)
        val textViewRegister = findViewById<TextView>(R.id.haveAccount)
        val editTextEmail= findViewById<EditText>(R.id.email)
        val buttonSubmit = findViewById<Button>(R.id.buttonSubmit)

        textViewRegister.setOnClickListener{
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        buttonSubmit.setOnClickListener{
            val username = editTextUsername.text.toString()
            val password = editTextPassword.text.toString()
            val confirm = editTextConfirm.text.toString()
            val email = editTextEmail.text.toString()

            if((!username.isNullOrEmpty() && !password.isNullOrEmpty()) && (confirm == password)){
                val intent = Intent(this, DashboardActivity :: class.java)
                intent.putExtra("username", username)
                intent.putExtra("email", email)
                startActivity(intent)
            }
        }

    }
}