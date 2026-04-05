package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // View Binding-ის ინიციალიზაცია და ეკრანზე გამოჩენა
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // თუ აპლიკაცია პირველად იხსნება, ჩაიტვირთოს ShopFragment
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ShopFragment())
                .commit()
        }
    }
}