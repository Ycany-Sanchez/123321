package com.ycany.midtermpracticeact;
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView

class ProfileActivity : Activity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val textViewWelcome = findViewById<TextView>(R.id.textViewWelcome)
        val username = intent?.getStringExtra("username")

        intent?.getStringExtra("username")?.let{
            textViewWelcome.text = "Username $it."
        }

        intent?.getStringExtra("email")?.let{
            textViewWelcome.text = "Email $it."
        }



        textViewWelcome.setOnClickListener{
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("username", username)
            startActivity(intent)
        }
    }

}
