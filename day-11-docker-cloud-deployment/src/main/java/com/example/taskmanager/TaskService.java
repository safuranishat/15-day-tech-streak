package com.example.taskmanager;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> all() {
        return repo.findAll();
    }

    public Task get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task create(Task task) {
        task.setId(null);
        return repo.save(task);
    }

    public Task update(Long id, Task updatedTask) {
        Task existing = get(id);

        existing.setTitle(updatedTask.getTitle());
        existing.setStatus(updatedTask.getStatus());

        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.delete(get(id));
    }
}
