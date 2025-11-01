package com.practo.service.serviceImpl;

import com.practo.entity.ConsultationTime;
import com.practo.entity.Doctor;
import com.practo.entity.User;
import com.practo.exception.ConsultationException;
import com.practo.payload.ConsultationTimeDto;
import com.practo.repository.ConsultationTimeRepository;
import com.practo.repository.DoctorRepository;
import com.practo.service.ConsultationService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ConsultationServiceImpl implements ConsultationService {

    private ConsultationTimeRepository consultationTimeRepository;
    private ModelMapper mapper;
    private DoctorRepository doctorRepository;

    public ConsultationServiceImpl(ConsultationTimeRepository consultationTimeRepository, ModelMapper mapper, DoctorRepository doctorRepository) {
        this.consultationTimeRepository = consultationTimeRepository;
        this.mapper = mapper;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public ConsultationTimeDto addConsultationTime(ConsultationTimeDto dto, User user) {
        Doctor doctor = doctorRepository.findByUser(user).get();
        dto.setDoctor(doctor);
        Optional<ConsultationTime> byDoctorAndDateAndTime = consultationTimeRepository.findByDoctorAndDateAndTime(user.getId(), dto.getDate(), dto.getTime());
        if (byDoctorAndDateAndTime.isPresent()){
            throw new ConsultationException("Consultation is already exist");
        }
        ConsultationTime consultationTime = mapper.map(dto, ConsultationTime.class);
        consultationTime.setStatus("AVAILABLE");
        ConsultationTime save = consultationTimeRepository.save(consultationTime);
        return mapper.map(save,ConsultationTimeDto.class);

    }

    @Override
    public List<ConsultationTimeDto> getAllAvailable(long doctorId, User user) {
        List<ConsultationTime> available = consultationTimeRepository.findConsultationsByDoctorAndStatus(doctorId, "AVAILABLE");
        List<ConsultationTimeDto> collect = available.stream().map(e -> mapper.map(e, ConsultationTimeDto.class)).collect(Collectors.toList());

        return collect;
    }

    @Override
    public List<ConsultationTimeDto> getConsultationByDoctorId(User user) {
        List<ConsultationTime> booked = consultationTimeRepository.findConsultationsByDoctorAndStatus(user.getDoctor().getId(), "BOOKED");
        List<ConsultationTimeDto> collect = booked.stream().map(e -> mapper.map(e, ConsultationTimeDto.class)).collect(Collectors.toList());
        return collect;
    }

    @Override
    public ConsultationTimeDto updateConsultationTime(User user, ConsultationTimeDto dto) {
        ConsultationTime consultationTime=null;
        consultationTime = consultationTimeRepository.findByDoctorAndDateAndTime(user.getDoctor().getId(), dto.getDate(), dto.getTime()).get();

        // Update the existing instance with new values from the DTO
        consultationTime.setTime(dto.getTime());
        consultationTime.setDate(dto.getDate());
        consultationTime.setStatus("NOT-AVAILABLE");
        consultationTime.setDoctor(user.getDoctor());
        ConsultationTime save = consultationTimeRepository.save(consultationTime);
        return mapper.map(consultationTime,ConsultationTimeDto.class);
    }


}
