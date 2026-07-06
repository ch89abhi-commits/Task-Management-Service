package com.example.GetService;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.DTO.RequestUser;
 
import com.example.database.user;
import com.example.repo.repos;
import com.example.repo.usertest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReadService{

    public usertest userEntity=new usertest();
    private final repos userDetails;

    public String getUserDetails(String an){
        userEntity.getlocal();
        System.out.println("Service layer reached successfully");
        return "user find Successfully";
    }

    public String printUserDetails(RequestUser user){

        System.out.println("the user deatils are the ");
        System.out.println("the user name "+user.getName());
        System.out.println("the user adderss "+ user.getAddress());
        System.out.println("the user age "+ user.getAge());




        return "got the user details";
    }


    public String getName(long id){

        
        Optional<user> data=userDetails.findById(id);
        
            if(data.isPresent()){
                return data.get().getName();
            }
        return "no user find";



    }

    public void savingData(RequestUser value){

        
        user svUser=user.builder().name(value.getName()).email(value.getAddress()).build();
        userDetails.save(svUser);


    }

}
