package com.dcm.shriram.tbt.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TbtAttendee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String sapNo;
    private String department;
    private String contractor;
    
    
}