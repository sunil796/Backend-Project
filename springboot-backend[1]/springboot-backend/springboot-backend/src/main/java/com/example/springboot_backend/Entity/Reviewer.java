package com.example.springboot_backend.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="REVIEW")
public class Reviewer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    @Column(name="RID")
    private long rid;
    @Column(name="FIRST_NAME")
    private String firsttname;
    @Column(name="LAST_NAME")
    private String lastname;
    @Column(name="EMAIL")
    private String email;
}
