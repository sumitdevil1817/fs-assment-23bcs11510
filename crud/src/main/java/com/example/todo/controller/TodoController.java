package com.example.todo.controller;

import com.example.todo.model.Todo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final List<Todo> todoList = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    @GetMapping
    public List<Todo> getAllTodos() {
        return todoList;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Integer id) {
        Optional<Todo> maybeTodo = todoList.stream().filter(todo -> todo.getId().equals(id)).findFirst();
        return maybeTodo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        int id = nextId.getAndIncrement();
        Todo created = new Todo(id, todo.getTitle(), todo.getDescribe(), todo.isStatus());
        todoList.add(created);
        return ResponseEntity.created(URI.create("/api/todos/" + id)).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(@PathVariable Integer id, @RequestBody Todo updates) {
        Optional<Todo> maybeTodo = todoList.stream().filter(todo -> todo.getId().equals(id)).findFirst();
        if (maybeTodo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Todo existing = maybeTodo.get();
        existing.setTitle(updates.getTitle());
        existing.setDescribe(updates.getDescribe());
        existing.setStatus(updates.isStatus());

        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Integer id) {
        boolean removed = todoList.removeIf(todo -> todo.getId().equals(id));
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
