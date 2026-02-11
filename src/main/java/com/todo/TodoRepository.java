package com.todo;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class TodoRepository {
    private final static String FILE_PATH = "todos.json";
    private final ObjectMapper mapper;

    public TodoRepository() {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void saveTodo(List<Todo> todos) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(FILE_PATH), todos);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save Todo", e);
        }
    }

    public List<Todo> fetchAllTodos() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try {
            return mapper.readValue(file, mapper.getTypeFactory()
                    .constructCollectionType(List.class, Todo.class));

        } catch (IOException e) {
            throw new RuntimeException("Failed to fetch Todos", e);
        }
    }

}
