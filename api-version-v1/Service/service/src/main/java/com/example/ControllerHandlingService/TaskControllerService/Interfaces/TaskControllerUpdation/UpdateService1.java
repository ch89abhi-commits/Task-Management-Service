package com.example.ControllerHandlingService.TaskControllerService.Interfaces.TaskControllerUpdation;

public interface UpdateService1 {
    String updateTask(long taskId, long userId, String data);
    String updateAuthority(long taskId, long userId, String data);
}
