package com.example.SingletonReferences;

import org.springframework.stereotype.Service;

import com.example.Entities.TaskAuthority;
import com.example.EntityEnums.UserTaskRoles;

@Service
public class AuthorityStrategy {


    public static TaskAuthority AuthorityCreateStrategy(UserTaskRoles role,Long id){
 
        return   TaskAuthority.builder()
                                .userId(id)
                                .role(role)
                                .build();
    }
    
}
