package com.example.demo;

import com.example.demo.models.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/todo")
public class ToDoController   {

    @Autowired
    private ToDoService todoService;

    @GetMapping("/{id}")
    ResponseEntity<ToDo> ToDoId(@PathVariable long id){
         try {
            ToDo getId = todoService.GetById(id);
            return ResponseEntity.ok(getId); // 200 OK
         } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // 404
         }
    }

    @GetMapping
    ResponseEntity<List<ToDo>> getTodos(){
        return new ResponseEntity<List<ToDo>>(todoService.getTodos(), HttpStatus.OK);
    }

    @GetMapping("/page")
    ResponseEntity<Page<ToDo>> getPages(@RequestParam int pageno, @RequestParam int size){
        return new ResponseEntity<>(todoService.getAllPage(pageno, size), HttpStatus.OK);
    }

    @PostMapping("/create")
    ResponseEntity<ToDo> create(@RequestBody ToDo todo){                                                    
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @PutMapping
    ResponseEntity<ToDo> update(@RequestBody ToDo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteById(@PathVariable long id){
        todoService.deleteTodoById(id);
    }
}
