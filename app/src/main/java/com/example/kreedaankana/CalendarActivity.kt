package com.example.kreedaankana

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kreedaankana.data.SportsRepository
import com.example.kreedaankana.databinding.ActivityCalendarBinding
import com.example.kreedaankana.ui.CalendarSlotAdapter

class CalendarActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCalendarBinding
    private lateinit var calendarAdapter: CalendarSlotAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalendarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Ground Availability Board"

        calendarAdapter = CalendarSlotAdapter(emptyList())
        binding.rvCalendar.apply {
            layoutManager = LinearLayoutManager(this@CalendarActivity)
            adapter = calendarAdapter
        }

        SportsRepository.observeGroundSchedule {
            calendarAdapter.updateList(it) 
        }
    }
}
