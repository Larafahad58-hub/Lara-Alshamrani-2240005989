
package com.example.studytask

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodayViewModel(application: Application) : AndroidViewModel(application) {

    private val database = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "study_tasks_db"
    ).build()

    private val repository = TaskRepository(database.taskDao())

    private val _uiState = MutableStateFlow(TodayUiState())

    val uiState: StateFlow<TodayUiState> = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            val tasks = repository.getAllTasks()

            _uiState.update {
                it.copy(
                    isLoading = false,
                    tasks = tasks
                )
            }
        }
    }

    fun addTask(title: String, course: String) {
        if (title.isBlank() || course.isBlank()) return

        viewModelScope.launch {
            val nextId =
                (repository.getAllTasks().maxOfOrNull { it.id } ?: 0) + 1

            repository.insertTask(
                StudyTask(
                    id = nextId,
                    title = title.trim(),
                    course = course.trim()
                )
            )

            loadTasks()
        }
    }

    fun onTaskCheckedChange(task: StudyTask, done: Boolean) {
        viewModelScope.launch {
            repository.setDone(task.id, done)

            _uiState.update { state ->
                state.copy(
                    tasks = state.tasks.map {
                        if (it.id == task.id) {
                            it.copy(isDone = done)
                        } else {
                            it
                        }
                    },
                    message = if (done) "Marked as done" else null
                )
            }
        }
    }

    fun onDeleteTask(task: StudyTask) {
        viewModelScope.launch {
            repository.deleteTask(task.id)

            _uiState.update { state ->
                state.copy(
                    tasks = state.tasks.filter { it.id != task.id },
                    message = "Task deleted"
                )
            }
        }
    }

    fun onMessageShown() {
        _uiState.update {
            it.copy(message = null)
        }
    }
}
