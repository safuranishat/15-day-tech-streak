package com.example.taskmanager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    TaskRepository repo;

    @InjectMocks
    TaskService service;

    // Test 1: Check whether all tasks are returned
    @Test
    void allReturnsTasks() {

        when(repo.findAll())
                .thenReturn(List.of(new Task("Study", "TODO")));

        List<Task> result = service.all();

        assertEquals(1, result.size());
        verify(repo).findAll();
    }

    // Test 2: Check whether a task is retrieved by ID
    @Test
    void getReturnsTask() {

        Task task = new Task("Study", "TODO");

        when(repo.findById(1L))
                .thenReturn(Optional.of(task));

        Task result = service.get(1L);

        assertEquals("Study", result.getTitle());
    }

    // Test 3: Check whether a new task is created
    @Test
    void createSavesTask() {

        Task task = new Task("Learn Java", "TODO");

        when(repo.save(task)).thenReturn(task);

        Task result = service.create(task);

        assertEquals("Learn Java", result.getTitle());
        verify(repo, times(1)).save(task);
    }

    // Test 4: Check whether an existing task is updated
    @Test
    void updateChangesTask() {

        Task existing = new Task("Old Title", "TODO");
        existing.setId(1L);

        Task updated = new Task("New Title", "COMPLETED");

        when(repo.findById(1L))
                .thenReturn(Optional.of(existing));

        when(repo.save(existing))
                .thenReturn(existing);

        Task result = service.update(1L, updated);

        assertEquals("New Title", result.getTitle());
        assertEquals("COMPLETED", result.getStatus());

        verify(repo).save(existing);
    }

    // Test 5: Check whether a task is deleted
    @Test
    void deleteRemovesTask() {

        Task task = new Task("Study", "TODO");
        task.setId(1L);

        when(repo.findById(1L))
                .thenReturn(Optional.of(task));

        service.delete(1L);

        verify(repo).delete(task);
    }

    // Test 6: Check whether missing task throws an exception
    @Test
    void getThrowsExceptionWhenTaskNotFound() {

        when(repo.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                TaskNotFoundException.class,
                () -> service.get(99L)
        );
    }
}
