package com.example.todolist.todolist.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todolist.todolist.entity.Task;
import com.example.todolist.todolist.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController 
{
	@Autowired
	private TaskService taskService;
	
	@PostMapping
	public Task createTask(@RequestBody Task task)
	{
		return taskService.createTask(task);
	}
	
	@GetMapping
	public List<Task> getAllTask()
	{
		return taskService.getAllTask();
	}
	
	@GetMapping("/{id}")
	public Task geTaskById(@PathVariable Long id)
	{
		return taskService.getTaskById(id);
	}
	
	@PutMapping("/{id}")
	public Task updateTask(@PathVariable Long id, @RequestBody Task task)
	{
		return taskService.updateTask(id, task);
	}
	 @DeleteMapping("/{id}")
	    public void deleteTask(@PathVariable Long id) {
	        taskService.deleteTask(id);
	    }

	    @PatchMapping("/{id}/complete")
	    public Task markComplete(@PathVariable Long id) {
	        return taskService.markCompleted(id);
	    }
}
