package com.bivous.demo;

import com.bivous.demo.service.TodoService;
import com.bivous.demo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    // API to create all todos
    @PostMapping
    public Todo createTodo(@RequestBody Todo todo){
//        create todo
        return todoService.create(todo);
    }


//  API to get all todos
    @GetMapping
    public List<Todo> getAll(){
        return todoService.getList();
    }











}
