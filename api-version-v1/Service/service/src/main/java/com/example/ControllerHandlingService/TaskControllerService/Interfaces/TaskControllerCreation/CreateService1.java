package com.example.ControllerHandlingService.TaskControllerService.Interfaces.TaskControllerCreation;

import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.DTO.RequestDTO.TaskCreateRequestDTO;

public interface CreateService1 {
    String createTask(long userId, TaskCreateRequestDTO data);
    String createAuthority(long taskId, long userId, AuthorityCreateRequestDTO data);
}
