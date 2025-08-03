package com.WorkforceMgmtApplication.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    private String id;
    private String title;
    private String status;//status check krne ke liye
    private LocalDate startDate;
    private LocalDate dueDate;
    private String assignedTo; // assign ke liye
    private String priority;

    private List<Comment> comments = new ArrayList<>();
    private List<TaskActivity> activityLog = new ArrayList<>();
}
