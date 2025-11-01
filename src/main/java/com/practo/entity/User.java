package com.practo.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "email", nullable = false,unique=true)
    private String email;

    @Column(name = "password", nullable = false)
    @JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Column(name = "mobile", nullable = false, length = 15,unique = true)
    private String mobile;

    @Column(name = "role", nullable = false)
    @JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
    private String role;

    // One-to-one relationship with Doctor entity (if the user is a doctor)
    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
    private Doctor doctor;

    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
    private Patient patient;
}