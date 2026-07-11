package com.example.Entities;

import java.time.LocalDateTime;

import com.example.EntityEnums.TaskAssignedStatus;

 
 
 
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
@Table(name = "task")
public class Tasks extends BaseEntity {
   
    @OneToMany 
    @JoinColumn(name = "project_id",referencedColumnName = "id") // need to have thre cascade type properties;;
    private Long projectId;

    @Enumerated(EnumType.STRING)
    @Column(name = "task_status")
    private TaskAssignedStatus status;


    @Column(name="task_description",columnDefinition = "TEXT")
    @ToString.Exclude
    private String description; // laterly added to hte another data set as it is consiste of the text only;;

    // @Column(name = "task_assigned_created_at")
    // private LocalDateTime createdAt;
    
    @Column(name = "task_deadline",columnDefinition = "DATETIME")
    private LocalDateTime deadline;

    // adding the add authority;;'liked to its id;;

    @OneToOne(cascade = CascadeType.REMOVE,fetch = FetchType.LAZY)
    @JoinColumn(name = "task_info_id",referencedColumnName = "id")
    private TaskInformation taskAssignedData;




    
}
