package com.example.kreedaankana

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kreedaankana.data.SportsRepository
import com.example.kreedaankana.databinding.ActivityChallengeBinding
import com.example.kreedaankana.ui.SportItemAdapter

class ChallengeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityChallengeBinding
    private lateinit var challengeAdapter: SportItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChallengeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Challenge Board"

        challengeAdapter = SportItemAdapter(emptyList())
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@ChallengeActivity)
            adapter = challengeAdapter
        }

        SportsRepository.subscribeToChallenges { 
            challengeAdapter.updateList(it) 
        }

        binding.btnPost.setOnClickListener {
            val content = binding.editChallenge.text.toString().trim()
            if (content.isNotEmpty()) {
                SportsRepository.submitChallenge(content, "POST")
                binding.editChallenge.text?.clear()
            }
        }

        binding.btnReply.setOnClickListener {
            val content = binding.editChallenge.text.toString().trim()
            if (content.isNotEmpty()) {
                SportsRepository.submitChallenge(content, "REPLY")
                binding.editChallenge.text?.clear()
            }
        }
    }
}
