package com.example.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LeaderboardDao {
    @Query("SELECT * FROM leaderboard ORDER BY percentage DESC, score DESC, timestamp DESC LIMIT :limit")
    fun getTopScores(limit: Int): Flow<List<LeaderboardEntry>>

    @Query("SELECT * FROM leaderboard WHERE subjectName = :subjectName ORDER BY percentage DESC, score DESC, timestamp DESC LIMIT :limit")
    fun getTopScoresBySubject(subjectName: String, limit: Int): Flow<List<LeaderboardEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScore(entry: LeaderboardEntry)

    @Query("DELETE FROM leaderboard")
    suspend fun clearLeaderboard()
}
