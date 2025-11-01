package com.practo.payload;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.practo.entity.Doctor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ConsultationTimeDto {
    private Long id;
    private LocalDate date;
    private String status;
    private LocalTime time;
    @JsonIgnore
    private Doctor doctor;
}
