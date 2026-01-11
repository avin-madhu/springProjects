package com.springMongoDB.springMongoDB;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    //constructor injection
    TodoController(TodoService todoService){
        this.todoService = todoService;
    }

    //get all todos;
    @GetMapping
    public List<Todo> getAllTodos(){
        return todoService.getAllTodos();
    }

    @PostMapping
    public Todo createTodo(@Valid @RequestBody TodoDTO todoDTO){
        return todoService.createTodo(todoDTO);
    }

    @DeleteMapping("/{id}")
    public Todo deleteTodo(@PathVariable String id){
        return todoService.deleteTodo(id);
    }
}
