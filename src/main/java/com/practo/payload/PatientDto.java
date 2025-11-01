package com.practo.payload;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.practo.entity.Address;
import com.practo.entity.User;
import lombok.Data;

@Data
public class PatientDto {
    private Long id;
    @JsonIgnore
    private Address address;
    private User user;
    private String gender;
}
