package com.todo;

import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

@Command(name = "done", description = "Mark a task as completed")
public class MarkCompletedCommand implements Runnable {
    private final TodoService todoService;

    @Parameters(index = "0", description = "Index of the task")
    private int index;

    public MarkCompletedCommand(TodoService todoService) {
        this.todoService = todoService;
    }

    @Override
    public void run() {
        Todo todo = this.todoService.markCompleted(index);
        System.out.println(todo.getTitle() + " marked as completed!");
    }
}
