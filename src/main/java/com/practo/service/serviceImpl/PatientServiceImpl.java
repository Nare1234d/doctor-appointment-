package com.practo.service.serviceImpl;

import com.practo.entity.Address;
import com.practo.entity.Patient;
import com.practo.entity.User;
import com.practo.exception.PatientException;
import com.practo.payload.PatientDto;
import com.practo.repository.AddressRepository;
import com.practo.repository.PatientRepository;
import com.practo.repository.UserRepository;
import com.practo.service.PatientService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
public class PatientServiceImpl implements PatientService {

    private PatientRepository patientRepository;
    private AddressRepository addressRepository;
    private ModelMapper mapper;
    private UserRepository userRepository;

    public PatientServiceImpl(PatientRepository patientRepository, AddressRepository addressRepository, ModelMapper mapper, UserRepository userRepository) {
        this.patientRepository = patientRepository;
        this.addressRepository = addressRepository;
        this.mapper = mapper;
        this.userRepository = userRepository;
    }

    @Override
    public PatientDto updatePatient(PatientDto dto, long addressId, User user) {
        Address address = addressRepository.findById(addressId).orElseThrow(
                () -> new PatientException("Address not found with id: " + addressId)
        );
        Patient patient = patientRepository.findByUser(user).orElseThrow(
                () -> new PatientException("User not found with id: " + user.getId())
        );
        // Ensure the user's role is 'ROLE_Patient'
        if (!user.getRole().equals("ROLE_Patient")) {
            throw new PatientException("Unauthorized: Only patients can update their address");
        }

            // Set updated address for the patient
            patient.setAddress(address);
            patient.setGender(dto.getGender());

        Patient save = patientRepository.save(patient);
        return mapper.map(save,PatientDto.class);
    }
}
