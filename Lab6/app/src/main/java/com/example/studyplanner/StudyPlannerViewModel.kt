package com.example.studyplanner

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// The screen's state: everything the Screen needs to draw itself.
data class StudyPlannerUiState(
    val tasks: List<String> = emptyList()
)

// Owns the task list. It survives rotation, so the tasks are not lost.
class StudyPlannerViewModel : ViewModel() {

    var uiState by mutableStateOf(StudyPlannerUiState())
        private set

    fun addTask(title: String) {
        // TODO 1: If title is not blank, replace uiState with a copy whose
        //         tasks are the old tasks plus the trimmed title.
        if (title.isNotBlank()) {
            uiState = uiState.copy(tasks = uiState.tasks + title.trim())
        }
    }
}
