package com.WorkforceMgmtApplication.Service;

import com.WorkforceMgmtApplication.Model.Comment;
import com.WorkforceMgmtApplication.Model.Task;
import com.WorkforceMgmtApplication.Model.TaskActivity;
import com.WorkforceMgmtApplication.dto.CreateTaskRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final Map<String, Task> taskMap = new HashMap<>();

    public Task createTask(CreateTaskRequest request) {
        Task task = new Task();
        task.setId(UUID.randomUUID().toString());
        task.setTitle(request.getTitle());
        task.setStartDate(request.getStartDate());
        task.setDueDate(request.getDueDate());
        task.setAssignedTo(request.getAssignedTo());
        task.setPriority(request.getPriority());
        task.setStatus("ACTIVE");
        task.setComments(new ArrayList<>());
        task.setActivityLog(new ArrayList<>());

        task.getActivityLog().add(new TaskActivity("Task created", LocalDateTime.now()));
        taskMap.put(task.getId(), task);
        return task;
    }

   // buf fix
    public Task reassignTask(String taskId, String newStaff) {
        Task oldTask = taskMap.get(taskId);
        if (oldTask != null && !"CANCELLED".equals(oldTask.getStatus())) {
            oldTask.setStatus("CANCELLED");
            oldTask.getActivityLog().add(new TaskActivity("Task reassigned and cancelled", LocalDateTime.now()));

            // create new task for new staff
            Task newTask = new Task(UUID.randomUUID().toString(), oldTask.getTitle(), "ACTIVE", oldTask.getStartDate(), oldTask.getDueDate(), newStaff, oldTask.getPriority(), new ArrayList<>(), new ArrayList<>());
            newTask.getActivityLog().add(new TaskActivity("Task reassigned to " + newStaff, LocalDateTime.now()));
            taskMap.put(newTask.getId(), newTask);
            return newTask;
        }
        return null;
    }

    // bug fix
    public List<Task> getTasksByDateRange(LocalDate from, LocalDate to) {
        return taskMap.values().stream()
                .filter(task -> {
                    boolean isActive = "ACTIVE".equals(task.getStatus());
                    boolean isInRange = !task.getStartDate().isBefore(from) && !task.getStartDate().isAfter(to);
                    boolean isPastStillActive = task.getStartDate().isBefore(from) && isActive;
                    return isActive && (isInRange || isPastStillActive);
                })
                .collect(Collectors.toList());
    }


    public Task updatePriority(String taskId, String newPriority) {
        Task task = taskMap.get(taskId);
        if (task != null && !"CANCELLED".equals(task.getStatus())) {
            task.setPriority(newPriority);
            task.getActivityLog().add(new TaskActivity("Priority changed to " + newPriority, LocalDateTime.now()));
        }
        return task;
    }


    public List<Task> getTasksByPriority(String priority) {
        return taskMap.values().stream()
                .filter(task -> priority.equalsIgnoreCase(task.getPriority()) && !"CANCELLED".equals(task.getStatus()))
                .collect(Collectors.toList());
    }

    public Task addComment(String taskId, String user, String message) {
        Task task = taskMap.get(taskId);
        if (task != null) {
            Comment comment = new Comment(user, message, LocalDateTime.now());
            task.getComments().add(comment);
            task.getActivityLog().add(new TaskActivity(user + " commented: " + message, LocalDateTime.now()));
        }
        return task;
    }


    public Task getTaskById(String id) {
        return taskMap.get(id);
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(taskMap.values());
    }
}
