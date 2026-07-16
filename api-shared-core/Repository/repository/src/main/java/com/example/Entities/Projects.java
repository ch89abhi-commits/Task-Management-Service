package com.example.Entities;

 

import java.util.ArrayList;
import java.util.List;

import com.example.EntityEnums.TaskPriority;
import com.example.EntityEnums.TaskStatus;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
 
import jakarta.persistence.FetchType;
 
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Data
@EqualsAndHashCode(callSuper = true,onlyExplicitlyIncluded = false)
@ToString(onlyExplicitlyIncluded = false)
@Table(name = "projects")
public class Projects extends BaseEntity{

    @Column(name = "project_title",columnDefinition = "TEXT")
    @EqualsAndHashCode.Include
    private String title;

    @Column(name = "project_description",columnDefinition = "TEXT")
    private String description; // laterly it should to to a dedicate sserve as it is not reqired here as it is txt heavy;;

    @Enumerated(EnumType.STRING)
    @Column(name = "project_status")
    @EqualsAndHashCode.Include
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name ="project_priority")
    @EqualsAndHashCode.Include
    private TaskPriority priority;
 

    @OneToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY,orphanRemoval = true)
    @JoinColumn(name = "project_data",referencedColumnName = "id")
    @ToString.Exclude
    private TaskInformation taskData;

    @OneToMany(mappedBy = "projectId", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Tasks> allocatedTasks = new ArrayList<>();

     
}
