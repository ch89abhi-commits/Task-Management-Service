package com.example.CommonsImplementations;

import org.springframework.stereotype.Service;

import com.example.Entities.TaskAuthority;
import com.example.Entities.Tasks;

import com.example.EntityEnums.UserTaskRoles;
import com.example.SingletonReferences.AuthorityStrategy;


@Service
 
public class TaskAuthorityCreation {
   
// herer we can first the find the stategy based on that we can call upon that strategy to crate teh new authority to have
    public static  TaskAuthority addAuthority(Tasks task,Long userId, UserTaskRoles role){

        TaskAuthority tk= AuthorityStrategy.AuthorityCreateStrategy( role,userId);
        return tk;
        
 
    }



    
}
