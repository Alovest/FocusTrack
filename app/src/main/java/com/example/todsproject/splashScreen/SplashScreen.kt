package com.example.todsproject.splashScreen

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.todsproject.R
import com.example.todsproject.Registration.SignInActivity
import com.example.todsproject.databinding.SplashScreenBinding

class SplashScreen: AppCompatActivity() {
    private lateinit var binding: SplashScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = SplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnToAuthorizationFromSplachScreen.setOnClickListener {
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
        }

    }
}