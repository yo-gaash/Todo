package com.todo.Todo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.todo.Todo.Model.Todo;
import com.todo.Todo.Repository.TodoRepository;

@Service
public class TodoService {
	
	private final TodoRepository todoRepository;
	
	public TodoService(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}
	
	public Todo createTodo(Todo todo) {
		return todoRepository.save(todo);
	}
	
	public Todo getByid(Long id) {
		return todoRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo not Found"));
	}
	
	public List<Todo> getTodos(){
		return todoRepository.findAll();
	}
	
	public Todo updateTodo(Long id, Todo updateTodo) {
		return todoRepository.findById(id)
				.map(todo -> {
					todo.setDescription(updateTodo.getDescription());
					todo.setCompleted(updateTodo.isCompleted());
					return todoRepository.save(todo);
				})
				.orElseThrow(() -> new RuntimeException("Product Not Found"));

	}
	
	public void deleteTodo(Long id) {
		todoRepository.deleteById(id);
	}
}
