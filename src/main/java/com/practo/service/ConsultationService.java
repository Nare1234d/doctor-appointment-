package com.practo.service;

import com.practo.entity.User;
import com.practo.payload.ConsultationTimeDto;

import java.util.List;

public interface ConsultationService {
    ConsultationTimeDto addConsultationTime(ConsultationTimeDto dto, User user);

    List<ConsultationTimeDto> getAllAvailable(long doctorId, User user);

    List<ConsultationTimeDto> getConsultationByDoctorId(User user);

    ConsultationTimeDto updateConsultationTime(User user, ConsultationTimeDto dto);
}
