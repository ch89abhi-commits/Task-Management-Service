package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entities.Tasks;

public interface TaskAssignedRepository extends JpaRepository<Tasks,Long> {
    
}
