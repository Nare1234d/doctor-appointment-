package com.practo.payload;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.practo.entity.*;
import lombok.Data;

@Data
public class DoctorDto {
    private Long id;
    private Integer experience;
    private String bio;
    private Specialization specialization;
    @JsonIgnore
    private Address address;
    private User user;
    private String qualification;
    private String gender;
}
