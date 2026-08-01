package com.example.Observers;

import java.util.Vector;

import com.example.Entities.Tasks;
import com.example.Interfaces.NotificationStrategy;
import com.example.Interfaces.TaskObserver;

public class NotificationObserverEngine implements TaskObserver {

    private Vector<NotificationStrategy> strategies=new Vector<>();

    @Override
    public void update(Tasks task) {
        // Logic to send notification about the task
        //sednding the notidiucat
        for(NotificationStrategy  it: strategies){
            it.sendNotification(task, null);
        }
    }


    public void addNotificationStrategy(NotificationStrategy st){
        strategies.add(st);
    }
    
}
