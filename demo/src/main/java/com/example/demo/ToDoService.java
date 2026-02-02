package com.example.demo;

import com.example.demo.models.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ToDoService {
    @Autowired
    private ToDoRepository todoRepository;

    public ToDo createTodo (ToDo todo){
        return todoRepository.save(todo);
    }

    public ToDo GetById (Long id){
        return todoRepository.findById(id).orElseThrow(()-> new RuntimeException("ToDo Not found"));
    }

    public Page<ToDo> getAllPage(int pageno, int size){
        Pageable pageable = PageRequest.of(pageno, size);
        return todoRepository.findAll(pageable);
    }

    public List<ToDo> getTodos(){
        return todoRepository.findAll();
    }

    public ToDo updateTodo(ToDo todo){
        return todoRepository.save(todo);
    }

    public void deleteTodoById(Long id){
        todoRepository.delete(GetById(id));
    }

    public void deleteTodo(ToDo todo){
        todoRepository.delete(todo);
    }
}

