package com.example.auth.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "personal_info")
public class PersonalInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "personal_info_seq")
    @SequenceGenerator(name = "personal_info_seq", sequenceName = "personal_info_seq", allocationSize = 1)
    private Long id;

    private String name;
    private LocalDate dob;
    private String fieldOfInterest;
    private String teachableThings;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public String getFieldOfInterest() { return fieldOfInterest; }
    public void setFieldOfInterest(String fieldOfInterest) { this.fieldOfInterest = fieldOfInterest; }

    public String getTeachableThings() { return teachableThings; }
    public void setTeachableThings(String teachableThings) { this.teachableThings = teachableThings; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}