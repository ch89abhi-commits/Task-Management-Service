package com.example.Observers;

import com.example.Entities.Tasks;
import com.example.Interfaces.NotificationStrategy;

public class NotificationObserverPopup  implements NotificationStrategy{

    @Override
    public void sendNotification(Tasks task, Long userId) {
        // TODO Auto-generated method stub
        
        System.out.println("notification sending thorugh the pop up strategy for the user");
        // callig the proxy method send the reqeues over the kafka to the implemtnation class



    }
    
}
