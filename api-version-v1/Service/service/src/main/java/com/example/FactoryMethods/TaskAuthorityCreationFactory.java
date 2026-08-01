package com.example.FactoryMethods;

import org.springframework.stereotype.Component;

import com.example.CommonsImplementations.TaskAuthorityCreation;
import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.Entities.TaskAuthority;
import com.example.Entities.Tasks;
import com.example.EntityEnums.UserTaskRoles;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TaskAuthorityCreationFactory {

    public static void addAuthority(Tasks task,Long userId,UserTaskRoles role){

       TaskAuthority auth= TaskAuthorityCreation.addAuthority(task, userId, role);

        task.getTaskAuthorities().add(auth);


    }
    public static TaskAuthority createAuthority(AuthorityCreateRequestDTO data){
        return TaskAuthority.builder()
                .id(data.getUserId())
                .role(data.getAuthorityDescription()).build();

    }

    
}
