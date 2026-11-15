package com.example.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studyplanner.ui.theme.StudyPlannerTheme

// Stateless: shows how many tasks there are.
@Composable
fun TaskCount(count: Int) {
    Text("You have $count study tasks")
}

// Stateless: a text field plus an Add button.
// It shows the text it receives and reports what the user did through the lambdas.
@Composable
fun AddTaskRow(
    text: String,
    onTextChange: (String) -> Unit,
    onAdd: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // TODO 7: Wire the input row.
        OutlinedTextField(
            value = text,                    // (a) the text this function receives
            onValueChange = onTextChange,    // (b) the event, passed on
            label = { Text("New task") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
        Button(onClick = onAdd) {            // (c) the event, passed on
            Text("Add")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddTaskRowPreview() {
    StudyPlannerTheme {
        AddTaskRow(
            text = "Read Ch. 2",
            onTextChange = {},
            onAdd = {},
        )
    }
}
