package com.example.kreedaankana

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.kreedaankana.data.SportsRepository
import com.example.kreedaankana.databinding.ActivityBookingBinding

class BookingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Ground Reservation"

        // Set up the Spinner with predefined slots
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, SportsRepository.groundSlots)
        binding.spinnerSlots.adapter = adapter

        binding.btnBook.setOnClickListener {
            val team = binding.editTeam.text.toString().trim()
            val slot = binding.spinnerSlots.selectedItem.toString()
            
            if (team.isEmpty()) {
                Toast.makeText(this, "Please enter your team name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            SportsRepository.requestBooking(team, slot) { success, message ->
                Toast.makeText(this, message, Toast.LENGTH_LONG).show()
                if (success) {
                    binding.editTeam.text?.clear()
                }
            }
        }
    }
}
