package com.wcsm.minhastarefas.repositories

import com.wcsm.minhastarefas.models.Task

class TasksRepository {

    val tasks get() = _tasks.toList()

    fun save(task: Task) {
        _tasks.add(task)
    }

    companion object {
        private val _tasks = mutableListOf<Task>()
    }
}