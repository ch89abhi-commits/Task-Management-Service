package com.example.DTO.ResponseDTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskCreatedResponseDTO {
    
    private long taskid;
    private String title;
    private String description;
    private String taskData;
}
