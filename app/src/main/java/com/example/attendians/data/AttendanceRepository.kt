package com.example.attendians.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class AttendanceRepository {
    private val auth: FirebaseAuth? = try { FirebaseAuth.getInstance() } catch (e: Exception) { null }
    private val databaseRef = try {
        FirebaseDatabase.getInstance("https://attendians-c706d-default-rtdb.asia-southeast1.firebasedatabase.app").reference.child("attendance")
    } catch (e: Exception) {
        null
    }

    val initialStudents = listOf(
        AttendanceRecord("1", "S101", "Alice Johnson", "Computer Science", "Section A", "Advanced Algorithms", "2026-12-09", "08:15 AM", "10:00 AM", true),
        AttendanceRecord("2", "S102", "Bob Smith", "Computer Science", "Section A", "Advanced Algorithms", "2026-12-09", "08:20 AM", "10:00 AM", true),
        AttendanceRecord("3", "S103", "Charlie Davis", "Computer Science", "Section A", "Advanced Algorithms", "2026-12-09", "08:35 AM", "10:00 AM", false),
        AttendanceRecord("4", "S104", "Diana Prince", "Information Technology", "Section B", "Database Systems", "2026-12-09", "09:00 AM", "11:00 AM", true),
        AttendanceRecord("5", "S105", "Ethan Hunt", "Information Technology", "Section B", "Database Systems", "2026-12-09", "09:05 AM", "11:00 AM", true),
        AttendanceRecord("6", "S106", "Fiona Gallagher", "Software Engineering", "Section C", "Web Development", "2026-12-09", "10:00 AM", "12:00 PM", true),
        AttendanceRecord("7", "S107", "George Clark", "Software Engineering", "Section C", "Web Development", "2026-12-09", "10:15 AM", "12:00 PM", false)
    )

    suspend fun getAttendanceRecords(): List<AttendanceRecord> = suspendCancellableCoroutine { continuation ->
        if (databaseRef == null) {
            continuation.resume(initialStudents)
            return@suspendCancellableCoroutine
        }

        databaseRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<AttendanceRecord>()
                for (child in snapshot.children) {
                    val record = child.getValue(AttendanceRecord::class.java)
                    if (record != null) {
                        list.add(record)
                    }
                }
                if (list.isNotEmpty()) {
                    continuation.resume(list)
                } else {
                    val map = initialStudents.associateBy { it.id }
                    databaseRef.setValue(map).addOnCompleteListener {
                        continuation.resume(initialStudents)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                continuation.resume(initialStudents)
            }
        })
    }

    suspend fun saveAttendanceRecord(record: AttendanceRecord): Boolean = suspendCancellableCoroutine { continuation ->
        if (databaseRef == null) {
            continuation.resume(true)
            return@suspendCancellableCoroutine
        }

        val key = if (record.id.isEmpty()) databaseRef.push().key ?: System.currentTimeMillis().toString() else record.id
        val finalRecord = record.copy(id = key)

        databaseRef.child(key).setValue(finalRecord).addOnCompleteListener { task ->
            continuation.resume(task.isSuccessful)
        }
    }
}
