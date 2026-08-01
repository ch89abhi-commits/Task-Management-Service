package com.example.Entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.example.EntityEnums.TaskAssignedStatus;
import com.example.EntityEnums.TaskPriority;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
 
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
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
@Data
@EqualsAndHashCode(callSuper = true,onlyExplicitlyIncluded = true)
@ToString(callSuper = true,onlyExplicitlyIncluded = false)
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Table(name = "tasks")
public class Tasks extends BaseEntity {
   

    @Column(name = "task_title",columnDefinition = "TEXT")
    @EqualsAndHashCode.Include
    private String title; 

    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "parent_task_id",referencedColumnName = "id",nullable = true) // need to have thre cascade type properties;;
    private Tasks parentTask; // need to add the bi direction values in the project table

    @Enumerated(EnumType.STRING)
    @Column(name = "task_status",nullable = false)
    private TaskAssignedStatus status;


    @Column(name="task_description",columnDefinition = "TEXT")
    @ToString.Exclude
    private String description; // laterly added to hte another data set as it is consiste of the text only;;

    // @Column(name = "task_assigned_created_at")
    // private LocalDateTime createdAt;
    
    
    @Enumerated(EnumType.STRING)
    @Column(name ="task_priority")
    @EqualsAndHashCode.Include
    private TaskPriority priority;
 


    @Column(name = "task_deadline",columnDefinition = "DATETIME")
    private LocalDateTime deadline;

    // adding the add authority;;'liked to its id;;

    @OneToOne(cascade = CascadeType.REMOVE,fetch = FetchType.LAZY,orphanRemoval = true)
    @JoinColumn(name = "task_info_id",referencedColumnName = "id")
    private TaskInformation taskAssignedData;


    @OneToMany(mappedBy = "taskId",fetch = FetchType.LAZY,cascade ={ CascadeType.REFRESH,CascadeType.PERSIST})
    @Builder.Default
    private List<TaskComment> taskThread=new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "task_mapped_authority",
        joinColumns = @JoinColumn(name = "task_id"),
        inverseJoinColumns = @JoinColumn(name="authority_id")

    )
    @Builder.Default
    // @ElementCollection
    // @JoinTable(
    //     name = "task_authority_mapped_task",
    //     joinColumns = @JoinColumn(name ="task_mapped_id")
    // )
    private Set<TaskAuthority> taskAuthorities=new HashSet<>();

    
}
