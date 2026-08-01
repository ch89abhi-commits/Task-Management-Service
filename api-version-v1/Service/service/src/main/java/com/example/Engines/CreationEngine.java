package com.example.Engines;


import org.springframework.stereotype.Component;

import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.DTO.RequestDTO.TaskCreateRequestDTO;
import com.example.Entities.TaskAuthority;
import com.example.Entities.Tasks;
import com.example.EntityEnums.UserTaskRoles;
import com.example.Enums.TaskEnums;
import com.example.FactoryMethods.TaskAuthorityCreationFactory;
import com.example.FactoryMethods.TaskCreationFactory;
import com.example.FactoryMethods.TaskMangerCreationFactory;
import com.example.Managers.TaskManager;

 

@Component
// it sshould be the singleton engine that is used to creat the tasks and assign it to the main task manger class'
 // this class need to be the static
// @RequiredArgsConstructor
public class CreationEngine {
    private static  TaskCreationFactory taskCreateFactory=null; // issue in considerring the stategy of the creation task;;
    private static TaskMangerCreationFactory taskmanagerCreateFactory=null;

     

    public static Tasks createNewTasks(TaskEnums type,TaskCreateRequestDTO data){
            taskCreateFactory = new TaskCreationFactory();// this is to be the singletop provided bu the IOC
             taskCreateFactory.setStrategy(type);
        return taskCreateFactory.createNewTask(data);
    }
    public static TaskManager createNewTaskManager(Long id){
                taskmanagerCreateFactory=new TaskMangerCreationFactory();
            return taskmanagerCreateFactory.createTaskManager(id);
    }

    public static void createTaskAuthority(Tasks task,Long userId,UserTaskRoles role){
        TaskAuthorityCreationFactory.addAuthority(task, userId, role);

        
    }
    public static TaskAuthority addTaskAuthority(AuthorityCreateRequestDTO data){
      return  TaskAuthorityCreationFactory.createAuthority(data);

        
    }

   
    
    
}
