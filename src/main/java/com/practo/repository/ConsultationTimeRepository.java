package com.practo.repository;

import com.practo.entity.ConsultationTime;
import com.practo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface ConsultationTimeRepository extends JpaRepository<ConsultationTime, Long> {

    // Query to check if a consultation exists with the same doctor, date, and time
    @Query("SELECT ct FROM ConsultationTime ct WHERE ct.doctor.id = :doctorId AND ct.date = :date AND ct.time = :time")
    Optional<ConsultationTime> findByDoctorAndDateAndTime(Long doctorId, LocalDate date, LocalTime time);

    @Query("SELECT ct FROM ConsultationTime ct WHERE ct.doctor.id = :doctorId AND ct.status = :status")
    List<ConsultationTime> findConsultationsByDoctorAndStatus(Long doctorId, String status);

    @Query("SELECT ct FROM ConsultationTime ct WHERE ct.doctor.id = :doctorId")
    List<ConsultationTime>findByDoctor(Long doctorId);

    @Query("SELECT ct FROM ConsultationTime ct WHERE ct.doctor.id = :doctorId AND ct.date = :date AND ct.time = :time AND ct.status= :status")
    Optional<ConsultationTime> findByDoctorAndDateAndTimeAndStatus(Long doctorId, LocalDate date, LocalTime time,String status);

}