package com.example.FactoryMethods;

import org.springframework.stereotype.Component;
 

import com.example.DTO.RequestDTO.TaskCreateRequestDTO;
import com.example.Entities.Tasks;
import com.example.Enums.TaskEnums;
import com.example.Interfaces.TaskCreateInterface;
import com.example.SingletonReferences.TaskStrategy;
 



// this is the singleton task factory that create a task;;;
@Component
public class TaskCreationFactory implements TaskCreateInterface {


    // need to consider the multi threading issue during the concurrency of the task creation;;;
    
   public  TaskCreateInterface taskstrategy=null;

    // public TaskCreationFactory(TaskEnums strategy){
    //     taskstrategy= TaskStrategy.TaskCreationStrategyFactory(strategy);
    // }
    public void setStrategy(TaskEnums strategy){
        taskstrategy= TaskStrategy.TaskCreationStrategyFactory(strategy);
    }

    @Override
    public Tasks createNewTask(TaskCreateRequestDTO data){
        return taskstrategy.createNewTask(data);
    }
}
