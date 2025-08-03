package com.WorkforceMgmtApplication.Controller;

import com.WorkforceMgmtApplication.Mapper;
import com.WorkforceMgmtApplication.Model.Comment;
import com.WorkforceMgmtApplication.Model.Task;
import com.WorkforceMgmtApplication.Model.TaskActivity;
import com.WorkforceMgmtApplication.Service.TaskService;
import com.WorkforceMgmtApplication.dto.CreateTaskRequest;
import com.WorkforceMgmtApplication.dto.TaskDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public TaskDto createTask(@RequestBody CreateTaskRequest request) {
        return Mapper.toDto(taskService.createTask(request));
    }

    @GetMapping
    public List<TaskDto> getAllTasks() {
        return taskService.getAllTasks().stream()
                .map(Mapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/range")
    public List<TaskDto> getTasksByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return taskService.getTasksByDateRange(from, to).stream()
                .map(Mapper::toDto)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}/priority")
    public TaskDto updatePriority(@PathVariable String id, @RequestParam String priority) {
        return Mapper.toDto(taskService.updatePriority(id, priority));
    }

    @GetMapping("/priority/{priority}")
    public List<TaskDto> getTasksByPriority(@PathVariable String priority) {
        return taskService.getTasksByPriority(priority).stream()
                .map(Mapper::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping("/{id}/comment")
    public TaskDto addComment(@PathVariable String id, @RequestParam String user, @RequestParam String message) {
        return Mapper.toDto(taskService.addComment(id, user, message));
    }

    @GetMapping("/{id}")
    public TaskDto getTaskById(@PathVariable String id) {
        return Mapper.toDto(taskService.getTaskById(id));
    }

    @PutMapping("/{id}/reassign")
    public TaskDto reassignTask(@PathVariable String id, @RequestParam String newAssignee) {
        return Mapper.toDto(taskService.reassignTask(id, newAssignee));
    }
}
