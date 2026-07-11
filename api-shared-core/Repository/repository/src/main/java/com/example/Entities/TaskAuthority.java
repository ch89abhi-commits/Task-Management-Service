package com.example.Entities;

import com.example.EntityEnums.UserTaskRoles;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@Table(name = "task_authority")
public class TaskAuthority extends BaseEntity  {
 

    @OneToMany
    @JoinColumn(name="task_id",referencedColumnName = "id")
    private Long taskId;

    @Column(name = "user_id",columnDefinition = "BIGINT")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_role")
    private UserTaskRoles role; 
    // add the status of the productivirty

    
}
