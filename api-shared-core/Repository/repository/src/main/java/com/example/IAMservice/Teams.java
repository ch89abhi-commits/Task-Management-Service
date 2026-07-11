package com.example.IAMservice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Teams {
    
    private Long id;

    private User TeamLead;
    
    // private List<User> members;

    private String teamName;

}
