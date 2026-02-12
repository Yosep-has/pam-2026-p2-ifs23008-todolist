package org.delcom.data

import org.delcom.controllers.TodoController
import org.delcom.repositories.ITodoRepository
import org.delcom.repositories.TodoRepository
import org.delcom.services.ITodoService
import org.delcom.services.TodoService
import org.koin.dsl.module

val todoModule = module {

    single<ITodoRepository> {
        TodoRepository()
    }

    single<ITodoService> {
        TodoService(get())
    }

    single {
        TodoController(get())
    }
}
