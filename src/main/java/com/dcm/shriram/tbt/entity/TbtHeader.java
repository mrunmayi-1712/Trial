package com.dcm.shriram.tbt.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class TbtHeader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String plant;
    private String division;
    private String department;
    private String section;
    private String location;
    private String dateTime;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "header_id")
    private List<TbtAttendee> attendees;
}