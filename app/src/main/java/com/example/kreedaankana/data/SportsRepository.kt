package com.example.kreedaankana.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

/**
 * Repository class to handle Firebase Firestore operations for bookings, challenges, and scores.
 */
object SportsRepository {
    private val firestoreInstance = FirebaseFirestore.getInstance()

    // Predefined slots for the ground
    val groundSlots = listOf(
        "06:00 AM - 08:00 AM",
        "08:00 AM - 10:00 AM",
        "10:00 AM - 12:00 PM",
        "02:00 PM - 04:00 PM",
        "04:00 PM - 06:00 PM",
        "06:00 PM - 08:00 PM"
    )

    fun requestBooking(team: String, slot: String, onComplete: (Boolean, String) -> Unit) {
        val bookingsRef = firestoreInstance.collection("ground_bookings")
        
        bookingsRef.whereEqualTo("time_slot", slot).get()
            .addOnSuccessListener { querySnapshot ->
                if (!querySnapshot.isEmpty) {
                    onComplete(false, "Slot already reserved by another team")
                } else {
                    val bookingData = hashMapOf(
                        "team_name" to team,
                        "time_slot" to slot,
                        "created_at" to System.currentTimeMillis()
                    )
                    bookingsRef.add(bookingData)
                        .addOnSuccessListener { onComplete(true, "Booking successful") }
                        .addOnFailureListener { e -> onComplete(false, e.localizedMessage ?: "Error saving booking") }
                }
            }
            .addOnFailureListener { e -> onComplete(false, e.localizedMessage ?: "Network error") }
    }

    fun subscribeToChallenges(updateCallback: (List<String>) -> Unit) {
        firestoreInstance.collection("community_challenges")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, _ ->
                val resultList = snapshot?.documents?.map {
                    val content = it.getString("msg_content") ?: ""
                    val category = it.getString("msg_type") ?: "POST"
                    "[$category] $content"
                } ?: emptyList()
                updateCallback(resultList)
            }
    }

    fun submitChallenge(content: String, type: String) {
        val entry = hashMapOf(
            "msg_content" to content,
            "msg_type" to type,
            "timestamp" to System.currentTimeMillis()
        )
        firestoreInstance.collection("community_challenges").add(entry)
    }

    fun fetchLiveScores(onData: (List<String>) -> Unit) {
        firestoreInstance.collection("match_scores")
            .orderBy("updated_at", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, _ ->
                val scores = snapshot?.documents?.map { 
                    val tA = it.getString("team_a") ?: "Team A"
                    val tB = it.getString("team_b") ?: "Team B"
                    val score = it.getString("score") ?: "0-0"
                    "$tA $score $tB"
                } ?: emptyList()
                onData(scores)
            }
    }

    fun postNewScore(teamA: String, teamB: String, score: String) {
        val data = mapOf(
            "team_a" to teamA,
            "team_b" to teamB,
            "score" to score,
            "updated_at" to System.currentTimeMillis()
        )
        firestoreInstance.collection("match_scores").add(data)
    }

    fun observeGroundSchedule(onRefresh: (List<Pair<String, String?>>) -> Unit) {
        firestoreInstance.collection("ground_bookings")
            .addSnapshotListener { snapshot, _ ->
                val bookings = snapshot?.documents?.associate { 
                    (it.getString("time_slot") ?: "") to (it.getString("team_name") ?: "Unknown")
                } ?: emptyMap()
                
                val statusList = groundSlots.map { slot ->
                    slot to bookings[slot]
                }
                onRefresh(statusList)
            }
    }
}
