package com.WorkforceMgmtApplication.dto;

import com.WorkforceMgmtApplication.Model.Comment;
import com.WorkforceMgmtApplication.Model.TaskActivity;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
public class TaskDto {
    private String id;
    private String title;
    private String status;
    private String priority;
    private String assignedTo;
    private LocalDate startDate;
    private LocalDate dueDate;
    private List<Comment> comments;
    private List<TaskActivity> activityLog;
}
