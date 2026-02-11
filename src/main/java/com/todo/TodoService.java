package com.todo;

import java.util.List;
import java.util.ArrayList;

public class TodoService {
    private List<Todo> todos = new ArrayList<>();
    private int nextId = 1;
    private TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
        this.todos = this.getAllTodos();
        this.nextId = this.todos.stream().mapToInt(Todo::getId).max().orElse(0) + 1;
    }

    public Todo addTodo(String title) {
        Todo todo = new Todo(nextId, title);
        this.todos.add(todo);
        this.nextId++;
        this.todoRepository.saveTodo(this.todos);
        return todo;
    }

    public List<Todo> getAllTodos() {
        return this.todoRepository.fetchAllTodos();
    }

    public Todo markCompleted(int index) {
        for (Todo todo : this.todos) {
            if (todo.getId() == index) {
                if (!todo.isCompleted()) {
                    todo.markCompleted();
                    this.todoRepository.saveTodo(this.todos);
                }
                return todo;
            }
        }
        return null;
    }

    public boolean deleteTodo(int id) {
        List<Todo> newList = this.todos.stream().filter(todo -> todo.getId() != id).toList();
        if (newList.isEmpty()) {
            return false;
        }
        this.todoRepository.saveTodo(newList);
        return true;
    }
}
