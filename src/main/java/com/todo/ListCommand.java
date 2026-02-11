package com.todo;

import java.util.List;

import picocli.CommandLine.Command;

@Command(name = "list", description = "List all todos")
public class ListCommand implements Runnable {

    private TodoService todoService;

    public ListCommand(TodoService todoService) {
        this.todoService = todoService;
    }

    @Override
    public void run() {
        List<Todo> todos = todoService.getAllTodos();
        if (todos.isEmpty()) {
            System.out.println(ConsoleColor.red("No todos found!"));
            return;
        }

        for (Todo todo : todos) {
            String status = todo.isCompleted() ? "completed at " + new CustomDate(todo.getCompletedAt()).get()
                    : "pending";
            String line = "[" + todo.getId() + "] "
                    + todo.getTitle() + "\n"
                    + "    Created On : " + new CustomDate(todo.getCreatedAt()).get() + "\n"
                    + "    Status     : " + status + "\n"
                    + "-------------------------------------------------";
            if (todo.isCompleted()) {
                System.out.println(ConsoleColor.green(line));
            } else {
                System.out.println(ConsoleColor.yellow(line));
            }
        }

    }
}
