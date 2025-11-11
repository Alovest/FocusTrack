package com.example.todsproject

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.replace
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.todsproject.databinding.ActivityMainBinding
import com.example.todsproject.fragments.CalendarFragment
import com.example.todsproject.fragments.ListFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.flFragment) as NavHostFragment
        val navController = navHostFragment.navController

        setupActionBarWithNavController(navController)

        val listFragment = ListFragment()
        val calendarFragment = CalendarFragment()

        binding.btmNav.setOnNavigationItemSelectedListener {
            when(it.itemId){
                R.id.listFragmentOfNav -> goToFagment(listFragment)
                R.id.calendarFragmentOfNav -> goToFagment(calendarFragment)
            }
            true
        }

    }

    private fun goToFagment(fragment: Fragment){
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.flFragment, fragment)
            .commit()
    }

}