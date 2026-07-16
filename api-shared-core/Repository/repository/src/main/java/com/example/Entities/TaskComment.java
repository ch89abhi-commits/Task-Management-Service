package com.example.Entities;

 

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(onlyExplicitlyIncluded = true,callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Table(name = "task_comments")
public class TaskComment  extends BaseEntity{


    @Column(name = "task_message",columnDefinition = "MEDIUMTEXT")
    @ToString.Include
    private String textComment;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id",referencedColumnName = "id")
    private Tasks taskId;



    
    // private Long documentId;
    // this is the document id of the contatiner that contains all teh document like any format, txt,zip,excel,ppt into the single 

}
