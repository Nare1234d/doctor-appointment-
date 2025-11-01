package com.practo.service;

import com.practo.entity.User;
import com.practo.payload.PatientDto;

public interface PatientService {
    PatientDto updatePatient(PatientDto dto, long addressId, User user);
}
