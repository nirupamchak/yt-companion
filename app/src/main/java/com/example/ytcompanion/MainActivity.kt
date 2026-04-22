package com.example.ytcompanion

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ytcompanion.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.playButton.setOnClickListener {
            val query = binding.input.text.toString()
            binding.status.text = "Searching: $query"
        }
    }
}