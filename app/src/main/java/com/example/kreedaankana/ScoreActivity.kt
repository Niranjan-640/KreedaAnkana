package com.example.kreedaankana

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kreedaankana.data.SportsRepository
import com.example.kreedaankana.databinding.ActivityScoreBinding
import com.example.kreedaankana.ui.ScoreWallAdapter

class ScoreActivity : AppCompatActivity() {
    private lateinit var binding: ActivityScoreBinding
    private lateinit var wallAdapter: ScoreWallAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScoreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Match Score Wall"

        wallAdapter = ScoreWallAdapter(emptyList())
        binding.rvScores.apply {
            layoutManager = LinearLayoutManager(this@ScoreActivity)
            adapter = wallAdapter
        }

        SportsRepository.fetchLiveScores { 
            wallAdapter.updateList(it) 
        }

        binding.btnUpdateScore.setOnClickListener {
            val tA = binding.editTeamA.text.toString().trim()
            val tB = binding.editTeamB.text.toString().trim()
            val scoreVal = binding.editCurrentScore.text.toString().trim()
            
            if (tA.isNotEmpty() && tB.isNotEmpty() && scoreVal.isNotEmpty()) {
                SportsRepository.postNewScore(tA, tB, scoreVal)
                binding.editTeamA.text?.clear()
                binding.editTeamB.text?.clear()
                binding.editCurrentScore.text?.clear()
                Toast.makeText(this, "Broadcasted to all users!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Fill team names and score", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
