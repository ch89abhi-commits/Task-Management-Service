package com.example.TaskController.TaskInterfaces;

public interface DeleteTask {
    public String deleteTask(long taskId,long userId);
    public String deleteTaskAuthority(long taskId,long userId);
}
