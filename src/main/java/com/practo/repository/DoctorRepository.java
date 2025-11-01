package com.practo.repository;

import com.practo.entity.Doctor;
import com.practo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    Optional<Doctor> findByUser(User user);
}
