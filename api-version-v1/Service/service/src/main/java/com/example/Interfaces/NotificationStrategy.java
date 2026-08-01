package com.example.Interfaces;


import com.example.Entities.Tasks;

public interface NotificationStrategy {
    
    void sendNotification(Tasks task, Long userId);

}
