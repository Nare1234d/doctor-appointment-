package com.practo.service;

import com.practo.entity.User;
import com.practo.payload.DoctorDto;

import java.util.List;

public interface DoctorService {
    DoctorDto updateDoctorDetails(DoctorDto dto, long addressId, long specializationId, User user);

    DoctorDto getDoctorById(long doctorId, User user);

    void deleteDoctor(long doctorId, User user);

    List<DoctorDto> getAllDoctors(User user, int pageNo, int pageSize, String sortBy, String sortDir);
}
