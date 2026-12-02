package com.example.minitasks.web;

import com.example.minitasks.domain.SimpleTask;
import com.example.minitasks.service.TaskService;
import com.example.minitasks.web.dto.CreateTaskDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/v1/ping")
    public String pingV1() {
        return "pong";
    }

    @GetMapping("/v1/tasks")
    public List<SimpleTask> getAllTasksV1() {
        return taskService.getAllTasks();
    }

    @PostMapping("/v1/tasks")
    @ResponseStatus(HttpStatus.CREATED)
    public SimpleTask createTaskV1(@RequestBody CreateTaskDTO dto) {
        return taskService.createTask(dto);
    }

    @GetMapping("/v1/tasks/{id}")
    public ResponseEntity<SimpleTask> getTaskByIdV1(@PathVariable String id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/v2/tasks")
    public ResponseEntity<List<SimpleTask>> getAllTasksV2() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @PostMapping("/v2/tasks")
    public ResponseEntity<SimpleTask> createTaskV2(@RequestBody CreateTaskDTO dto) {
        SimpleTask task = taskService.createTask(dto);

        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/v2/tasks/{id}")
                .buildAndExpand(task.getId())
                .toUri();

        return ResponseEntity.created(location).body(task);
    }

    @GetMapping("/v2/tasks/{id}")
    public ResponseEntity<SimpleTask> getTaskByIdV2(@PathVariable String id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
