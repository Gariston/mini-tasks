package com.example.minitasks.service;

import com.example.minitasks.domain.SimpleTask;
import com.example.minitasks.web.dto.CreateTaskDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final List<SimpleTask> tasks = new ArrayList<>();

    public SimpleTask createTask(CreateTaskDTO dto) {
        String cleanTitle = dto.getTitle() != null ? dto.getTitle().strip() : "";
        SimpleTask task = new SimpleTask(cleanTitle);
        tasks.add(task);
        return task;
    }

    public List<SimpleTask> getAllTasks() {
        return List.copyOf(tasks);
    }

    public Optional<SimpleTask> getTaskById(String id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }
}