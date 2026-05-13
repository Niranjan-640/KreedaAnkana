package com.example.kreedaankana.localdb

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class TeamProfile(
    @PrimaryKey val id: Int = 1,
    val teamName: String,
    val captain: String,
    val contact: String
)

@Entity
data class MatchHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val opponent: String,
    val score: String,
    val date: String
)
