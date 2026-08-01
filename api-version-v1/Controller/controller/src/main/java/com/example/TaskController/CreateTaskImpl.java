package com.example.TaskController;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ControllerHandlingService.TaskControllerService.Interfaces.CreateService;
import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.DTO.RequestDTO.TaskCreateRequestDTO;
import com.example.TaskController.TaskInterfaces.CreateTask;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/createTask")
@RequiredArgsConstructor
public class CreateTaskImpl implements CreateTask {
    private final CreateService taskCreateService;
  

    @Override
    @PostMapping("/authority")
    public String addcreationAuthority(long taskId, long userId, AuthorityCreateRequestDTO data) {
        // Implement the logic to add creation authority here
        
        return "Creation authority added successfully";
    }


    @Override
    @PostMapping("/task")
    public String createTask(long userId, TaskCreateRequestDTO data) {
       
        taskCreateService.createTask(userId, data);
        
        return "task created successfully" ;
    }
    
}
