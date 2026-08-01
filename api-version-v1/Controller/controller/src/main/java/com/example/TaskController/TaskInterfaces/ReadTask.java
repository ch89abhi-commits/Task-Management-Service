package com.example.TaskController.TaskInterfaces;

public interface ReadTask {
    public String readTask(long taskId,long userId);
    public String readAllTask(long userId);
    public String readAllTaskByRole(long userId,String role);
}
