package com.example.ControllerHandlingService.TaskControllerService;

import org.springframework.stereotype.Service;

import com.example.ControllerHandlingService.TaskControllerService.Interfaces.CreateService;
import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.DTO.RequestDTO.TaskCreateRequestDTO;
import com.example.Managers.SupremeTaskManager;
import com.example.Managers.TaskManager;

import lombok.RequiredArgsConstructor;





@Service
@RequiredArgsConstructor
public class CreateServiceImpl implements CreateService {
    private final SupremeTaskManager supremeTaskManager;
    
    @Override
    public String createTask(long userId, TaskCreateRequestDTO data) {
        // Implementation for creating a task
    //  supremeTaskManager.createNewTask(data, userId,data.getCreationType());
        TaskManager tk =supremeTaskManager.getTaskManager(userId);
        tk.createNewTask(data, data.getCreationType());
        // tk.notify();

        return "Task created for user: " + userId + " with data: " + data;
    }

    @Override
    public String createAuthority(long taskId, long userId, AuthorityCreateRequestDTO data) {
        // Implementation for creating authority
        TaskManager tk =supremeTaskManager.getTaskManager(userId);
      tk.createTaskAuthority(taskId, data);

        return "Authority created for task: " + taskId + ", user: " + userId + " with data: " + data;
    }
    
}
