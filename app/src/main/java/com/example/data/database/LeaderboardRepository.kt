package com.example.data.database

import kotlinx.coroutines.flow.Flow

class LeaderboardRepository(private val leaderboardDao: LeaderboardDao) {
    fun getTopScores(limit: Int = 10): Flow<List<LeaderboardEntry>> =
        leaderboardDao.getTopScores(limit)

    fun getTopScoresBySubject(subjectName: String, limit: Int = 10): Flow<List<LeaderboardEntry>> =
        leaderboardDao.getTopScoresBySubject(subjectName, limit)

    suspend fun insertScore(entry: LeaderboardEntry) {
        leaderboardDao.insertScore(entry)
    }

    suspend fun clearLeaderboard() {
        leaderboardDao.clearLeaderboard()
    }
}
