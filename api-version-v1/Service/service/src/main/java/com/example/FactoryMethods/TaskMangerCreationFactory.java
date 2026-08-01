package com.example.FactoryMethods;

import org.springframework.stereotype.Component;

import com.example.Managers.TaskManager;


@Component
public class TaskMangerCreationFactory {

    // here also the strategies will come as the ways to notifiy the customeer or the user about the notisgicaiton systmem;;
    
    public  TaskManager createTaskManager(Long id){ 
        return new TaskManager(id);
    }
}
