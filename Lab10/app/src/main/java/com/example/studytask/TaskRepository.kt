
package com.example.studytask

class TaskRepository(
    private val taskDao: TaskDao
) {
    suspend fun getAllTasks(): List<StudyTask> {
        return taskDao.getAllTasks()
    }

    suspend fun insertTask(task: StudyTask) {
        taskDao.insertTask(task)
    }

    suspend fun setDone(id: Int, done: Boolean) {
        taskDao.setDone(id, done)
    }

    suspend fun deleteTask(id: Int) {
        taskDao.deleteTask(id)
    }
}
