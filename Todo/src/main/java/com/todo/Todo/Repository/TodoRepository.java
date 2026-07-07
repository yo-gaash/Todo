package com.todo.Todo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todo.Todo.Model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{
	
}
