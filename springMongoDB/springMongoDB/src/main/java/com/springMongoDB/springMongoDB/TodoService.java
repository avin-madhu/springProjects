package com.springMongoDB.springMongoDB;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    TodoService(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }


    public List<Todo> getAllTodos() {
        return todoRepository.findByDeletedFalse();
    }

    public Todo createTodo(TodoDTO todoDTO){

        Todo todo = new Todo();
        todo.setTitle(todoDTO.getTitle());
        return todoRepository.save(todo);
    }

    public Todo deleteTodo(String id){
        Todo todoToDelete = todoRepository.findById(id).orElseThrow();
        todoToDelete.setDeleted(true);
        return todoRepository.save(todoToDelete);
    }
}
