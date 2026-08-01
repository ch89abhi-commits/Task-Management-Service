package com.example.TaskController.TaskInterfaces;


import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.DTO.RequestDTO.TaskCreateRequestDTO;

public interface CreateTask {
    public String createTask(long userId,TaskCreateRequestDTO data);
    public String addcreationAuthority(long taskId,long userId,AuthorityCreateRequestDTO data);
  
    
    
}
