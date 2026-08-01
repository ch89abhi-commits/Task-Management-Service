package com.example.Observers;

import com.example.Entities.Tasks;
import com.example.Interfaces.NotificationStrategy;

public class NotificationObserverMessage implements NotificationStrategy {

    @Override
    public void sendNotification(Tasks task, Long userId) {
        // TODO Auto-generated method stub
        System.out.println("sending the notifcation through the messaging applicaiton ");
    }
    
}
