package com.example.Entities;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@MappedSuperclass
@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded=false)
public class BaseEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "id",columnDefinition = "BIGINT",updatable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;

    // auditng @ enable jpa auditing
    @CreatedDate
    @Column(name="created_at",nullable=false,updatable=false,columnDefinition = "DATETIME")
    @EqualsAndHashCode.Include
    private LocalDateTime createdAt;

    @CreatedDate
    @Column(name="deleted_at",columnDefinition = "DATETIME")
    private LocalDateTime deleteAt;

    @LastModifiedDate
    @Column(name="updated_at",nullable = false ,columnDefinition = "DATETIME")
    @ToString.Include
    private LocalDateTime updatedAt;

}
