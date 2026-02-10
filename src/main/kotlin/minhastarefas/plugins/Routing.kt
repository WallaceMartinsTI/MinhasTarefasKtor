package com.wcsm.minhastarefas.plugins

import com.wcsm.minhastarefas.models.Task
import com.wcsm.minhastarefas.repositories.TasksRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val repository = TasksRepository()

    routing {
        get("/tasks") {
            call.respond(repository.tasks)
        }

        post("/tasks") {
            val task = call.receive<Task>()
            repository.save(task)
            call.respondText(
                "Task was created!",
                status = HttpStatusCode.Created
            )
        }
    }
}
