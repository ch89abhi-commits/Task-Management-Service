package com.example.TaskController;

import com.example.TaskController.TaskInterfaces.ReadTask;

public class ReadTaskImpl implements ReadTask {
    @Override
    public String readTask(long taskId, long userId) {
        // Implementation for reading a specific task
        return "Read task with ID: " + taskId + " for user ID: " + userId;
    }

    @Override
    public String readAllTask(long userId) {
        // Implementation for reading all tasks for a specific user
        return "Read all tasks for user ID: " + userId;
    }

    @Override
    public String readAllTaskByRole(long userId, String role) {
        // Implementation for reading all tasks based on user role
        return "Read all tasks for user ID: " + userId + " with role: " + role;
    }
    
}
