package com.example.SingletonReferences;

import org.springframework.stereotype.Service;

import com.example.Enums.TaskEnums;
import com.example.Interfaces.TaskCreateInterface;

import com.example.TaskCreationImpl.CreateTaskCreation;
import com.example.TaskCreationImpl.DependingTaskCreation;

import com.example.TaskCreationImpl.ScheduledTaskCreation;




@Service // this is to  be the singleton as this is just the normal creation of hte classes as per the design 
public class TaskStrategy {

    private final static CreateTaskCreation taskStrategy1=new CreateTaskCreation();
    private final  static ScheduledTaskCreation taskStrategy2 =new  ScheduledTaskCreation();
    private final static DependingTaskCreation taskStrategy3=new DependingTaskCreation();

    public static TaskCreateInterface TaskCreationStrategyFactory(TaskEnums data){

        if(data==TaskEnums.BASIC){
            return taskStrategy1;
        }
        else if(data==TaskEnums.SCHEDULED_TIME){
            return taskStrategy2;
        }
        else if(data==TaskEnums.SCHEDULED_TASK){
            return taskStrategy3;
        }

        return null;

    }


    
}
