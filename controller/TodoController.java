package com.example.todo_app.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo_app.model.Todo;
import com.example.todo_app.service.TodoService;


@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/todos")
public class TodoController {
	
	@Autowired
	private TodoService todoService;
	
	
	@PostMapping
	public ResponseEntity<?> addTodo(@RequestBody Todo todo)
	{
		try {
			
			Todo newTodo = todoService.addTodo(todo);
			return new ResponseEntity<>(newTodo,HttpStatus.BAD_REQUEST);	
		}
		catch(Exception e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("{id}")
	public Optional<Todo> getTodo(@PathVariable Long id)
	{
		return todoService.getTodo(id);
	}
	
	@GetMapping
	public List<Todo> getAllTodo()
	{
		return todoService.getAllTodo();
	}
	
	@PutMapping("/{id}")
	public Todo updateTodo(@PathVariable Long id, @RequestBody Todo todo) {
	    return todoService.updateTodo(id, todo);
	}
	
	@DeleteMapping("{id}")
	public String deleteTodo(@PathVariable Long id) {
		return todoService.deleteTodo(id);
	}
}
