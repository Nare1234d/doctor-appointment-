package com.practo.service.serviceImpl;

import com.practo.entity.Doctor;
import com.practo.entity.Patient;
import com.practo.entity.User;
import com.practo.exception.UserException;
import com.practo.payload.JwtDto;
import com.practo.payload.LoginDto;
import com.practo.payload.UserDto;
import com.practo.repository.DoctorRepository;
import com.practo.repository.PatientRepository;
import com.practo.repository.UserRepository;
import com.practo.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {


    private UserRepository userRepository;
    private ModelMapper mapper;
    private JwtService jwtService;
    private DoctorRepository doctorRepository;
    private PatientRepository patientRepository;

    public UserServiceImpl(UserRepository userRepository, ModelMapper mapper, JwtService jwtService, DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.userRepository = userRepository;
        this.mapper = mapper;
        this.jwtService = jwtService;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Override
    public UserDto registerDoctor(UserDto dto) {
        User user = mapper.map(dto, User.class);
        user.setPassword(BCrypt.hashpw(user.getPassword(),BCrypt.gensalt(5)));
        user.setRole("ROLE_Doctor");
        Optional<User> byEmail = userRepository.findByEmail(user.getEmail());
        if (byEmail.isPresent()){
            throw new UserException("Already email exist");
        }
        Optional<User> byMobile = userRepository.findByMobile(user.getMobile());
        if (byMobile.isPresent()){
            throw new UserException("Already mobile exist");
        }
            User save = userRepository.save(user);
        if (save.getRole().equals("ROLE_Doctor")){
            Doctor doctor=new Doctor();
            doctor.setUser(save);
            doctorRepository.save(doctor);
        }
            return mapper.map(save,UserDto.class);
    }

    @Override
    public UserDto registerPatient(UserDto dto) {
        User user = mapper.map(dto, User.class);
        user.setPassword(BCrypt.hashpw(user.getPassword(),BCrypt.gensalt(5)));
        user.setRole("ROLE_Patient");
        Optional<User> byEmail = userRepository.findByEmail(user.getEmail());
        if (byEmail.isPresent()){
            throw new UserException("Already email exist");
        }
        Optional<User> byMobile = userRepository.findByMobile(user.getMobile());
        if (byMobile.isPresent()){
            throw new UserException("Already mobile exist");
        }
        User save = userRepository.save(user);
        if (save.getRole().equals("ROLE_Patient")){
            Patient patient=new Patient();
            patient.setUser(save);
            patientRepository.save(patient);
        }

            return mapper.map(save,UserDto.class);

    }

    @Override
    public JwtDto verifyLogin(LoginDto dto) {
        String email = dto.getEmail();
        String mobile = dto.getMobile();
        User user=null;

        //set email as priority
        if (email!=null && !email.isEmpty()){
            user = userRepository.findByEmail(email).get();
        }else if (mobile!=null && !mobile.isEmpty()){
            user = userRepository.findByMobile(mobile).get();
        }else {
            throw new RuntimeException("Either email or mobile must be provided.");
        }

        if (BCrypt.checkpw(dto.getPassword(), user.getPassword())){
            String accessToken = jwtService.generateAccessToken(user);
            String refreshToken = jwtService.generateRefreshToken(user);
            JwtDto jwtDto=new JwtDto();
            jwtDto.setType("JWT Token");
            jwtDto.setAccessToken(accessToken);
            jwtDto.setRefreshToken(refreshToken);
            return jwtDto;
        }else {
            throw new RuntimeException("Password is Incorrect");
        }
    }

    @Override
    public JwtDto generateRefreshToken(String refreshToken) {
        String username = jwtService.getUsername(refreshToken);
        User user=null;
        if (username!=null){
            Optional<User> byEmail = userRepository.findByEmail(username);
            Optional<User> byMobile = userRepository.findByMobile(username);
            if (byEmail.isPresent()){
                user=byEmail.get();
            }else if (byMobile.isPresent()){
                user=byMobile.get();
            }
        }
        String newAccessToken = jwtService.generateAccessToken(user);
        String newRefreshToken = jwtService.generateRefreshToken(user);
        JwtDto jwtDto=new JwtDto();
        jwtDto.setType("JWT Token");
        jwtDto.setAccessToken(newAccessToken);
        jwtDto.setRefreshToken(newRefreshToken);
        return jwtDto;
    }
}
