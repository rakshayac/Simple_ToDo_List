package com.example.todolist.todolist.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todolist.todolist.entity.Task;
import com.example.todolist.todolist.repository.TaskRepository;

@Service
public class TaskService 
{
	@Autowired
	private TaskRepository taskRepository;
	
	public Task createTask(Task task)
	{
		return taskRepository.save(task);
	}
	
	public List<Task> getAllTask()
	{
		return taskRepository.findAll();
	}
	
	public Task getTaskById(Long id)
	{
		return taskRepository.findById(id).orElseThrow();
	}
	public Task updateTask(Long id, Task newTask)
	{
		Task task=taskRepository.findById(id).orElseThrow();
		task.setTitle(newTask.getTitle());
		task.setDescription(newTask.getDescription());
		task.setDuedate(newTask.getDuedate());
		task.setCreatedAt(newTask.getCreatedAt());
		task.setCompleted(newTask.isCompleted());
		return taskRepository.save(task);
	}
	
	public String deleteTask(Long id)
	{
		taskRepository.deleteById(id);
		return "Deleted Done";
	}
	public Task markCompleted(Long id) {
	    Task task = taskRepository.findById(id).orElseThrow();
	    task.setCompleted(true);
	    return taskRepository.save(task);
	}
}
