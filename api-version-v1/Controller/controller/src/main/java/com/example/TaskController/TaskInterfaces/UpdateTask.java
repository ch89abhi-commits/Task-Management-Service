package com.example.TaskController.TaskInterfaces;

public interface UpdateTask {
    public String updateTask(long taskId,long userId);
    public String updateTaskAuthority(long taskId,long userId);
}
