package com.example.Observers;

import org.springframework.stereotype.Service;

import com.example.Entities.Tasks;
import com.example.Interfaces.TaskObserver;
import com.example.repo.TaskRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@Service
public class DatabaseObserver implements TaskObserver {
    
    private final TaskRepository taskRepository;
    
    @Override
    @Transactional
    public void update(Tasks task) {
        // Code to save the task to the database
        taskRepository.save(task);

    }

  
    
}
