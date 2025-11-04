package com.example.sectionaeveningimplicitintents

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val webButton: Button = findViewById(R.id.webButton)
        val dialButton: Button = findViewById<Button>(R.id.dialButton)
        val emailButton: Button = findViewById<Button>(R.id.emailButton)

        webButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(intent)
        }

       dialButton.setOnClickListener {
           val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:03345674532"))
           startActivity(intent)
       }

        emailButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply{
                data = Uri.parse("mailto:asif232@gmail.com")
                putExtra(Intent.EXTRA_SUBJECT, "Welcome Party at 9:00 AM")
                putExtra(Intent.EXTRA_TEXT, "All IoC students are invited!")

            }
            startActivity(intent)
        }


    }
}