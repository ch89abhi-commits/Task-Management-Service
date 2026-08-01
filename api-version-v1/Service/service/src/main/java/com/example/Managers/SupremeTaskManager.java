package com.example.Managers;

 
import java.util.HashMap;
 
import java.util.Map;

import org.springframework.stereotype.Component;


import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.DTO.RequestDTO.TaskCreateRequestDTO;
import com.example.Engines.CreationEngine;
import com.example.Entities.TaskAuthority;
import com.example.Entities.Tasks;
import com.example.EntityEnums.UserTaskRoles;
import com.example.Enums.TaskEnums;



import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SupremeTaskManager  {
    
  
    private Map<Long, TaskManager> taskManagers = new HashMap<>(); // list of hte users v/s their the task managers
    private Map<Long ,Long> userMappedTaskManager=new HashMap<>();// list of the usersid  vs the task manager id;
    private Map<Long,TaskManager> userToTaskManager =new HashMap<>();
    public static SupremeTaskManager getInstance() {
        return new SupremeTaskManager();
    }


 
    public void notify(Tasks task ) {
        // Logic to notify the user about the task
        // iterator over the tasks authority aadn on that task do the notify all of them 

        

     
    }

    public Tasks createNewTask(TaskCreateRequestDTO task,long id,TaskEnums strategy){

        Tasks created=CreationEngine.createNewTasks(strategy, task);
// iterrate to the complete authority class and then assgin to each of them it to the task mangers;;;
       taskManagers.get(id).addTasks(created);
     
        return created;
    }


// this is to be the internall function used by only this class if the no task manger is empty
    public void createTaskManger(Long id){
        TaskManager created=CreationEngine.createNewTaskManager(id);
        taskManagers.put(id, created);
    }

    public void createAuthority(Tasks task,Long id,UserTaskRoles role){
       CreationEngine.createTaskAuthority(task, id, role);

       
    }
    
    public TaskManager getTaskManager(Long id){
        for (Map.Entry<Long, TaskManager> entry : taskManagers.entrySet()) {
            if(id==entry.getKey()){
                return entry.getValue();
            }
        }
        
        return null;
    }
    
    
    public void addAuthority(long taskId,long userId,AuthorityCreateRequestDTO data){
        // important points/
        // long taskManagerId=userMappedTaskManager.get(userId);
        TaskManager tk= userToTaskManager.get(userId);
        Tasks task=tk.getTasks(taskId);
        task.getTaskAuthorities().forEach((auth)->{
            TaskManager ti=userToTaskManager.get(auth.getId());
            TaskAuthority authority= CreationEngine.addTaskAuthority(data);
            ti.addAuthority(taskId, authority);
            
        });
        
        // tk.updateTaskAuthority(taskMagerid,TaskAuthorityDTOclass.mappedto(data) );
        
        return;
        
    }
    
    
     
    public TaskManager getUserTaskManager(long userId){

        long taskId=userMappedTaskManager.get(Long.valueOf(userId)) ;
        return taskManagers.get(taskId);
    }

 
    
}
