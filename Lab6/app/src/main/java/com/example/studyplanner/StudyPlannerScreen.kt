package com.example.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studyplanner.ui.theme.StudyPlannerTheme

// The Route owns the state: it gets the ViewModel and holds the draft text.
@Composable
fun StudyPlannerRoute(viewModel: StudyPlannerViewModel = viewModel()) {
    // TODO 2: The Route owns the draft text (rememberSaveable, starts as "").
    var draft by rememberSaveable { mutableStateOf("") }

    StudyPlannerScreen(
        uiState = viewModel.uiState,
        draft = draft,
        // TODO 3: Store what the user types in draft.
        onDraftChange = { draft = it },
        // TODO 4: Ask the ViewModel to add draft, then clear draft.
        onAddTask = {
            viewModel.addTask(draft)
            draft = ""
        }
    )
}

// The Screen is stateless: it only draws what it is handed.
// State flows down (uiState, draft); events flow up (onDraftChange, onAddTask).
@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TaskCount(count = uiState.tasks.size)

            // TODO 5: Show the input row.
            AddTaskRow(text = draft, onTextChange = onDraftChange, onAdd = onAddTask)

            // TODO 6: Show one Text for every task.
            uiState.tasks.forEach { task -> Text("• $task") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudyPlannerScreenPreview() {
    StudyPlannerTheme {
        StudyPlannerScreen(
            uiState = StudyPlannerUiState(
                tasks = listOf("Read Ch. 2", "Finish Lab 6")
            ),
            draft = "",
            onDraftChange = {},
            onAddTask = {}
        )
    }
}
