package com.example.DTO.RequestDTO;

import com.example.EntityEnums.UserTaskRoles;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthorityCreateRequestDTO {
    private String authorityName;
    private UserTaskRoles authorityDescription;
    private long userId;
 
}
