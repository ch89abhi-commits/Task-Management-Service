package com.example.Observers;

 

import com.example.Entities.Tasks;
import com.example.Interfaces.TaskObserver;
 

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class LoggingObserver implements TaskObserver{


    @Override// here it is not requied
    public void update(Tasks task) {
        System.out.println("Task has been updated."+ task.toString());
    }
    
}
