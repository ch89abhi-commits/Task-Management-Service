package com.example.Interfaces;


import com.example.DTO.RequestDTO.TaskCreateRequestDTO;
import com.example.Entities.Tasks;

public interface TaskCreateInterface {

    public Tasks createNewTask(TaskCreateRequestDTO data);
}
