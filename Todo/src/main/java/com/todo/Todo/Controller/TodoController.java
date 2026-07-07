package com.todo.Todo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todo.Todo.Model.Todo;
import com.todo.Todo.Service.TodoService;

@RestController
@RequestMapping("/api/todo")
public class TodoController {
	
	private final TodoService todoService;
	
	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}
	
	@PostMapping()
	public ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
		return new ResponseEntity<>(todoService.createTodo(todo),HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Todo> getTodo(@PathVariable Long id){
		try {
			Todo todo = todoService.getByid(id);
			return ResponseEntity.ok(todo);
		}
		catch(RuntimeException exception){
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping
	public ResponseEntity<List<Todo>> getTodos(){
		return new ResponseEntity<List<Todo>>(todoService.getTodos(),HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Todo> updateTodo(@PathVariable Long id, @RequestBody Todo todo){
		return new ResponseEntity<>(todoService.updateTodo(id,todo),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public void deleteTodo(@PathVariable Long id){
		todoService.deleteTodo(id);
	}
}
