package com.WorkforceMgmtApplication;

import com.WorkforceMgmtApplication.Model.Task;
import com.WorkforceMgmtApplication.dto.TaskDto;

public class Mapper {
    public static TaskDto toDto(Task task) {
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getStatus(),
                task.getPriority(),
                task.getAssignedTo(),
                task.getStartDate(),
                task.getDueDate(),
                task.getComments(),
                task.getActivityLog()
        );
    }
}
