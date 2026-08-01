package com.example.ControllerHandlingService.TaskControllerService.Interfaces.TaskControllerDeletion;

public interface DeleteService1 {
    String deleteTask(long taskId);
    String deleteAuthority(long taskId, long userId);
}
