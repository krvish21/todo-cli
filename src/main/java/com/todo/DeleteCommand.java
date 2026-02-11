package com.todo;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "delete", description = "Delete a task")
public class DeleteCommand implements Runnable {

    private final TodoService todoService;

    public DeleteCommand(TodoService todoService) {
        this.todoService = todoService;
    }

    @Parameters(index = "0", description = "The todo task id")
    private int id;

    @Override
    public void run() {
        boolean deleted = this.todoService.deleteTodo(id);
        if (deleted) {
            System.out.println(ConsoleColor.green("Deleted Successfully!"));
        } else {
            System.err.println(ConsoleColor.red("Could not find task with id: " + id));
        }
    }
}
