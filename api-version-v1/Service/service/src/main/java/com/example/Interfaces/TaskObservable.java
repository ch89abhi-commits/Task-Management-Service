package com.example.Interfaces;

import com.example.Entities.Tasks;

public interface TaskObservable {
    
    void addObserver(TaskObserver observer);
    void removeObserver(TaskObserver observer);
    void notifyObservers(Tasks task);
}
