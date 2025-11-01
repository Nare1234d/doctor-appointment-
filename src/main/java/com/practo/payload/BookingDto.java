package com.practo.payload;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.practo.entity.Doctor;
import com.practo.entity.Patient;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class BookingDto {
    private Long id;
    private LocalDate date;
    private LocalTime time;
    @JsonIgnore
    private Doctor doctor;
    @JsonIgnore
    private Patient patient;
}
