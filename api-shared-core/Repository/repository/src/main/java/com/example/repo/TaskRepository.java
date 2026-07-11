package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entities.Projects;

public interface TaskRepository extends JpaRepository<Projects,Long> {

    
}
