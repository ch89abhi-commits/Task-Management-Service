package com.example.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RequestUserDTO {
    private String name;
    private int age;
    private String department;
    private String designation;
    private String manager;   
}
