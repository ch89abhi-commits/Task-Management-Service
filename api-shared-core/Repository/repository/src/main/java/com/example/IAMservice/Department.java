package com.example.IAMservice;

 

import groovy.transform.builder.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Department {

    private Long id;

    private String name;

    private User head;

    private  Long DepartmentCode;

    // private List<Teams> DepartmentTeams;
    
    
}
