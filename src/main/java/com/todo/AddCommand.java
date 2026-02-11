package com.todo;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "add", description = "Adds a new todo")
public class AddCommand implements Runnable {

    private final TodoService todoService;

    public AddCommand(TodoService todoService) {
        this.todoService = todoService;
    }

    @Parameters(index = "0", description = "The todo task description")
    private String task;

    @Override
    public void run() {
        Todo todo = todoService.addTodo(task);

        System.out.println("Todo created");
        System.out.println("[" + todo.getId() + "] "
                + todo.getTitle()
                + " (pending)");

    }
}
