package com.practo.payload;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.practo.entity.Doctor;
import com.practo.entity.Patient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String name;
    @Email
    private String email;
    @JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
    @NotEmpty@NotNull
    private String password;
    @NotEmpty@NotNull
    private String mobile;
    @JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
    private String role;
    private Doctor doctor;
    private Patient patient;

}
