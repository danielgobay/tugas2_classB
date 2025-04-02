package com.example.myapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapp.databinding.ActivityHome2Binding
import com.example.myapp.databinding.ActivityMainBinding

class HomeActivity2 : AppCompatActivity() {
    private lateinit var binding : ActivityHome2Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_home2)
        binding = ActivityHome2Binding.inflate(layoutInflater)
        setContentView(binding.root)


        val btnshare= findViewById<Button>(R.id.btnshare)
       btnshare.setOnClickListener {
         Toast.makeText(this,"Halo, ini adalah Toas",Toast.LENGTH_SHORT).show()

        }

        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "text/plain"
        intent.putExtra(Intent.EXTRA_TEXT, "Halo! Ini adalah teks yang ingin saya bagikan.")
        startActivity(Intent.createChooser(intent, "Bagikan melalui"))


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}