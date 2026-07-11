package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
 
import org.springframework.stereotype.Repository;

import com.example.Entities.user;

@Repository
public interface repos extends JpaRepository<user,Long>{//entity class and the primary key that is the class



    // public String  findbyName(int id);

    

    

    

   
}
