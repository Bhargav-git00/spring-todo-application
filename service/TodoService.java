package com.example.todo_app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todo_app.model.Todo;
import com.example.todo_app.repository.TodoRepository;

@Service
public class TodoService {
	
	@Autowired
	private TodoRepository todoRepository;
	
	
	// post 
	public Todo addTodo(Todo todo)
	{
		return todoRepository.save(todo);
	}
	
	//get by id todo
	public Optional<Todo> getTodo(Long id)
	{
		return todoRepository.findById(id);
	}
	
	// get all todo
	public List<Todo> getAllTodo()
	{
		return todoRepository.findAll();
	}
	
	// put
	public Todo updateTodo(Long id, Todo updatedTodo) {

	    Todo existingTodo = todoRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));

	    existingTodo.setTitle(updatedTodo.getTitle());
	    existingTodo.setDescription(updatedTodo.getDescription());
	    existingTodo.setStatus(updatedTodo.getStatus());

	    return todoRepository.save(existingTodo);
	}
	
	// delete
	public String deleteTodo(Long id)
	{
		todoRepository.deleteById(id);
		return "Todo Deleted ! ";
	}
}
