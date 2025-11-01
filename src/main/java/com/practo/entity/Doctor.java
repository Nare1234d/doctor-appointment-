package com.practo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="doctor")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "experience")
    private Integer experience;

    @Column(name = "bio", length = 2000)
    private String bio;

    @ManyToOne
    @JoinColumn(name = "specialization_id")
    @JsonIgnore
    private Specialization specialization;

    @ManyToOne(fetch =FetchType.LAZY )
    @JoinColumn(name = "address_id")
    private Address address;

    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @Column(name = "qualification")
    private String qualification;

    @Column(name = "gender", nullable = false)
    private String gender;

}