package com.WorkforceMgmtApplication.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TaskActivity {
    private String message;
    private LocalDateTime timestamp;
}
