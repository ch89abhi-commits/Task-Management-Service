package com.example.DTO.RequestDTO;


import java.time.LocalDateTime;

import com.example.EntityEnums.TaskPriority;
import com.example.Enums.TaskEnums;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskCreateRequestDTO {
   private String title;
    private String description;
    private String taskInternaldata;
    private LocalDateTime deadline;
    private TaskPriority priority;
    private TaskEnums CreationType;
}
