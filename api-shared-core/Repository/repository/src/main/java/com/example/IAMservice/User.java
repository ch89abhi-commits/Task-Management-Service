package com.example.IAMservice;

// import java.util.List;

 
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor

public class User {

        private Long id;

        private UserData userDetails;

        private String email;

        // private Long employCode;

        private String grade;

        private String designation;

        private String empId;

        private Department department;

        private Teams teams;

        // private List<UserData> role; // important to have the roles of the member



    
}
