package com.example.Mappers;
 
import com.example.DTO.RequestDTO.AuthorityCreateRequestDTO;
import com.example.Entities.TaskAuthority;

public class TaskAuthorityDTOclass {

    public  static TaskAuthority mappedto(AuthorityCreateRequestDTO data){
        return TaskAuthority.builder()
               .role(data.getAuthorityDescription())
               .userId(Long.valueOf(data.getUserId()))
               .build();
               
    }
    
}
