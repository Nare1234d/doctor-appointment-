package com.practo.service.serviceImpl;

import com.practo.entity.*;
import com.practo.entity.User;
import com.practo.exception.DoctorException;
import com.practo.exception.UserException;
import com.practo.payload.DoctorDto;
import com.practo.repository.AddressRepository;
import com.practo.repository.DoctorRepository;
import com.practo.repository.SpecializationRepository;
import com.practo.repository.UserRepository;
import com.practo.service.DoctorService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorServiceImpl implements DoctorService {

    private DoctorRepository doctorRepository;
    private AddressRepository addressRepository;
    private SpecializationRepository specializationRepository;
    private UserRepository userRepository;
    private ModelMapper mapper;

    public DoctorServiceImpl(DoctorRepository doctorRepository, AddressRepository addressRepository, SpecializationRepository specializationRepository, UserRepository userRepository, ModelMapper mapper) {
        this.doctorRepository = doctorRepository;
        this.addressRepository = addressRepository;
        this.specializationRepository = specializationRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }


    @Override
    public DoctorDto updateDoctorDetails(DoctorDto dto, long addressId, long specializationId, User user) {
        Address address = addressRepository.findById(addressId).get();
        Specialization specialization = specializationRepository.findById(specializationId).get();

        Doctor doctor = doctorRepository.findByUser(user).get();
        // Ensure the user's role is 'ROLE_Doctor'
        if (!user.getRole().equals("ROLE_Doctor")){
            throw new DoctorException("Unauthorized: Only patients can update their address");
        }

        // Set updated address for the doctor
        doctor.setAddress(address);
        doctor.setSpecialization(specialization);
        doctor.setBio(dto.getBio());
        doctor.setGender(dto.getGender());
        doctor.setExperience(dto.getExperience());
        doctor.setQualification(dto.getQualification());

        Doctor save = doctorRepository.save(doctor);
        return mapper.map(save,DoctorDto.class);

    }

    @Override
    public DoctorDto getDoctorById(long doctorId, User user) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(
                ()->new DoctorException("Doctor not found with id : "+doctorId)
        );
        return mapper.map(doctor,DoctorDto.class);
    }

    @Override
    public void deleteDoctor(long doctorId, User user) {
        Optional<Doctor> byId = doctorRepository.findById(doctorId);
        if (byId.isPresent()){
            Doctor doctor = byId.get();
            doctorRepository.deleteById(doctor.getId());
            User user1 = userRepository.findById(user.getId()).orElseThrow(
                    () -> new UserException("User not exist with id: " + user.getName())
            );
            userRepository.deleteById(user1.getId());
        }else {
            throw new DoctorException("Doctor is not found with id: "+doctorId);
        }
    }

    @Override
    public List<DoctorDto> getAllDoctors(User user, int pageNo, int pageSize, String sortBy, String sortDir) {
        Pageable pageable=null;
        if (sortDir.equalsIgnoreCase("asc")){
            pageable = PageRequest.of(pageNo, pageSize, Sort.by(sortBy).ascending());
        } else if (sortDir.equalsIgnoreCase("desc")) {
            pageable=PageRequest.of(pageNo,pageSize, Sort.by(sortBy).descending());
        }else {
            pageable=PageRequest.of(pageNo,pageSize);
        }
        Page<Doctor> all = doctorRepository.findAll(pageable);
        List<Doctor> content = all.getContent();
        List<DoctorDto> collect = content.stream().map(e -> mapper.map(e, DoctorDto.class)).collect(Collectors.toList());
        return collect;
    }
}
