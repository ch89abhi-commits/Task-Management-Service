package com.example.TaskCreationImpl;

import com.example.DTO.RequestDTO.TaskCreateRequestDTO;
import com.example.Entities.Tasks;

import com.example.Interfaces.TaskCreateInterface;

public class DependingTaskCreation implements TaskCreateInterface {

    @Override
    public Tasks createNewTask(TaskCreateRequestDTO data) {
        return Tasks.builder()
                .title(data.getTitle())
                .description(data.getDescription())
                .priority(data.getPriority())
                .build();
    }
    
}
