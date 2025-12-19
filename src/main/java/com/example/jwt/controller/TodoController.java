package com.example.jwt.controller;

import com.example.jwt.models.Todos;
import com.example.jwt.service.TodoService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/todo")
@Slf4j
public class TodoController {
    @Autowired
    private TodoService todoService;

    //Create Todo
    @PostMapping("/create")
    ResponseEntity<Todos> createUser(@RequestBody Todos todo){
        Todos createdTodo = todoService.createTodo(todo);
        return new ResponseEntity<>(createdTodo,HttpStatus.CREATED);
    }

    //Get Todo By ID
    @ApiResponses(value={
            @ApiResponse(responseCode = "404",description = "Todo Not Found"),
            @ApiResponse(responseCode = "200",description = "Todo Recived Sucessfully")
    })
    @GetMapping("/{id}")
    ResponseEntity<Todos> getTodoById(@PathVariable long id){

        try{
            Todos getTodo = todoService.getTodoById(id);
            return new ResponseEntity<>(getTodo,HttpStatus.OK);
        } catch (RuntimeException e){
            log.info("Error");
            log.warn("Error in the warn");
            log.error("Exception: ",e);
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
    }

    //Get All Todo
    @GetMapping
    ResponseEntity<List<Todos>>getTodos(){
        return new ResponseEntity<List<Todos>>(todoService.getTodos(),HttpStatus.OK);
    }

    //Get All todos by pages
    @GetMapping("/page")
    ResponseEntity<Page<Todos>> getTodosPaged(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(todoService.getAllTodosPages(page,size),HttpStatus.OK);
    }

    //Update Todo
    @PutMapping
    ResponseEntity<Todos> updateTodoById(@RequestBody Todos todo)
    {
        return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    //Delete Todo
    @DeleteMapping("/{id}")
    void deleteTodoById(@PathVariable long id){
        todoService.deleteTodoById(id);
    }

}
