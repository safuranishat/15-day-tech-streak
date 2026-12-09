package com.example.taskmanager;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    TaskService service;

    // Test 7: GET all tasks
    @Test
    void getAllReturnsOk() throws Exception {

        when(service.all())
                .thenReturn(List.of(new Task("Study", "TODO")));

        mvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Study"));
    }

    // Test 8: GET a single task
    @Test
    void getTaskReturnsOk() throws Exception {

        when(service.get(1L))
                .thenReturn(new Task("Learn Java", "TODO"));

        mvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn Java"));
    }

    // Test 9: POST create a task
    @Test
    void createTaskReturnsCreated() throws Exception {

        when(service.create(any(Task.class)))
                .thenReturn(new Task("Practice SQL", "TODO"));

        mvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "title": "Practice SQL",
                        "status": "TODO"
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Practice SQL"));
    }
}
