package com.example.Entities;

import java.util.HashSet;
import java.util.Set;

import com.example.EntityEnums.UserTaskRoles;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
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
 

    @ManyToMany(mappedBy = "taskAuthorities") // neeed to have the many to many realtionship 
    @Builder.Default
    private Set<Tasks> tasks=new HashSet<>();

    @Column(name = "user_id",columnDefinition = "BIGINT")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_role")
    private UserTaskRoles role; 
    // add the status of the productivirty

    
}
