package com.example.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "task_data")
@ToString(onlyExplicitlyIncluded = false)
public class TaskInformation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",columnDefinition = "BIGINT")
    private Long id;

    @Column(name = "task_description",columnDefinition = "MEDIUMTEXT")
    private String TaskDescription;

    @Column(name = "task_approach",columnDefinition = "MEDIUMTEXT")
    private String TaskApproach;

    @Column(name = "task_handling",columnDefinition = "MEDIUMTEXT")
    private String TaskHandling;

}
