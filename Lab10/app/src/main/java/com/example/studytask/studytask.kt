
package com.example.studytask

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class StudyTask(
    @PrimaryKey val id: Int,
    val title: String,
    val course: String,
    val isDone: Boolean = false
)
