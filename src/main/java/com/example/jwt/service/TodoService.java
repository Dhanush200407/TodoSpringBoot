package com.example.jwt.service;


import com.example.jwt.models.Todos;
import com.example.jwt.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

//Bean
@Service
public class TodoService {
    //Autowire
    @Autowired
    private TodoRepository todoRepository;

    public Todos createTodo(Todos todo){
        return todoRepository.save(todo);
    }
    public Todos getTodoById(Long id){
        return todoRepository.findById(id).orElseThrow(() ->new RuntimeException("Todo not found"));
    }
    //display the todos by pages as 1 page have only 10 todos
    public Page<Todos> getAllTodosPages(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return todoRepository.findAll(pageable);
    }
    public List<Todos> getTodos()
    {
        return todoRepository.findAll();
    }

    public Todos updateTodo(Todos todo){
        return todoRepository.save(todo);
    }

    public void deleteTodoById(Long id){
        todoRepository.delete(getTodoById(id));
    }

    public void deleteTodo(Todos todo){
        todoRepository.delete(todo);
    }


}