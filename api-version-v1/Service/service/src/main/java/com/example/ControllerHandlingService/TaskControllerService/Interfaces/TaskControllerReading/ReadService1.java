package com.example.ControllerHandlingService.TaskControllerService.Interfaces.TaskControllerReading;

public interface ReadService1 {
    String readTask(long taskId);
    String readAuthority(long taskId, long userId);
}
