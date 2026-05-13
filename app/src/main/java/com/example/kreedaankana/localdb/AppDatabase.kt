package com.example.kreedaankana.localdb

import android.content.Context
import androidx.room.*

@Dao
interface SportsDao {
    @Query("SELECT * FROM TeamProfile WHERE id = 1")
    suspend fun getProfile(): TeamProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProfile(profile: TeamProfile)

    @Query("SELECT * FROM MatchHistory ORDER BY id DESC")
    suspend fun getHistory(): List<MatchHistory>

    @Insert
    suspend fun addMatch(match: MatchHistory)
}

@Database(entities = [TeamProfile::class, MatchHistory::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): SportsDao

    companion object {
        @Volatile private var instance: AppDatabase? = null
        fun get(ctx: Context) = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(ctx, AppDatabase::class.java, "kreeda_db").build().also { instance = it }
        }
    }
}
