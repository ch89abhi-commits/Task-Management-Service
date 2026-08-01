package com.example.ControllerHandlingService.TaskControllerService;

import org.springframework.stereotype.Service;

import com.example.ControllerHandlingService.TaskControllerService.Interfaces.ReadService;




@Service
public class ReadServiceImpl implements ReadService {
    @Override
    public String readTask(long taskId) {
        // Implement the logic to read a task based on the taskId
        return "Task details for taskId: " + taskId;
    }

    @Override
    public String readAuthority(long taskId, long userId) {
        // Implement the logic to read authority based on the taskId and userId
        return "Authority details for taskId: " + taskId + " and userId: " + userId;
    }
    
}
