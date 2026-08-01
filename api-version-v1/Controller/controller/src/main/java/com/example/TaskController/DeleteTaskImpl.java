package com.example.TaskController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TaskController.TaskInterfaces.DeleteTask;

@RestController
@RequestMapping("/deleteTask")
public class DeleteTaskImpl implements DeleteTask {
    @Override
    public String deleteTask(long taskId, long userId) {
        // Implement the logic to delete a task based on taskId and userId
        return "Task deleted successfully.";
    }

    @Override
    public String deleteTaskAuthority(long taskId, long userId) {
        // Implement the logic to delete task authority based on taskId and userId
        return "Task authority deleted successfully.";
    }
    
}
