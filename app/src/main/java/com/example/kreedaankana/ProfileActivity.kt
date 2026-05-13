package com.example.kreedaankana

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kreedaankana.databinding.ActivityProfileBinding
import com.example.kreedaankana.localdb.AppDatabase
import com.example.kreedaankana.localdb.MatchHistory
import com.example.kreedaankana.localdb.TeamProfile
import com.example.kreedaankana.ui.SportItemAdapter
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private val db by lazy { AppDatabase.get(this) }
    private lateinit var historyAdapter: SportItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "My Team Profile"

        historyAdapter = SportItemAdapter(emptyList())
        binding.rvHistory.apply {
            layoutManager = LinearLayoutManager(this@ProfileActivity)
            adapter = historyAdapter
        }

        loadData()

        binding.btnSave.setOnClickListener {
            val name = binding.editTeamName.text.toString().trim()
            val captain = binding.editCaptain.text.toString().trim()
            val contact = binding.editContact.text.toString().trim()

            if (name.isNotEmpty()) {
                lifecycleScope.launch {
                    db.dao().saveProfile(TeamProfile(teamName = name, captain = captain, contact = contact))
                    Toast.makeText(this@ProfileActivity, "Profile updated", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnAddHistory.setOnClickListener {
            val opponent = binding.editOpponent.text.toString().trim()
            val score = binding.editMatchScore.text.toString().trim()
            
            if (opponent.isNotEmpty() && score.isNotEmpty()) {
                val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                lifecycleScope.launch {
                    db.dao().addMatch(MatchHistory(opponent = opponent, score = score, date = date))
                    binding.editOpponent.text?.clear()
                    binding.editMatchScore.text?.clear()
                    loadHistory()
                }
            }
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            val profile = db.dao().getProfile()
            profile?.let {
                binding.editTeamName.setText(it.teamName)
                binding.editCaptain.setText(it.captain)
                binding.editContact.setText(it.contact)
            }
            loadHistory()
        }
    }

    private fun loadHistory() {
        lifecycleScope.launch {
            val history = db.dao().getHistory().map { 
                "${it.date}: vs ${it.opponent} (${it.score})" 
            }
            historyAdapter.updateList(history)
        }
    }
}
