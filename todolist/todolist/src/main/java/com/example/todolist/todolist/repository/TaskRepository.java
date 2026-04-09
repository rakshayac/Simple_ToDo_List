package com.example.todolist.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todolist.todolist.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}

