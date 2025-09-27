package com.devops.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devops.Entity.Task;
import com.devops.repository.TaskRepository;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Task createTask(Task task) {
        return repository.save(task);
    }

    public Task getTaskById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Task updateTask(Long id, Task task) {
        Task existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(task.getTitle());
            existing.setDescription(task.getDescription());
            existing.setCompleted(task.isCompleted());
            repository.save(existing);
        }
        return existing;
    }

    public void deleteTask(Long id) {
        repository.deleteById(id);
    }
}