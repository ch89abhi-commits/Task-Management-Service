package com.example.TaskController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TaskController.TaskInterfaces.UpdateTask;

@RestController
@RequestMapping("/updateTask")
public class UpdateTaskImpl implements UpdateTask {
    @Override
    public String updateTask(long taskId, long userId) {
        // Implement the logic to update a task here
        return "Task updated successfully";
    }

    @Override
    public String updateTaskAuthority(long taskId, long userId) {
        // Implement the logic to update task authority here
        return "Task authority updated successfully";
    }
    
}

