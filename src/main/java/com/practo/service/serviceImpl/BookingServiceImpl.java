package com.practo.service.serviceImpl;

import com.practo.entity.Booking;
import com.practo.entity.ConsultationTime;
import com.practo.entity.Doctor;
import com.practo.entity.User;
import com.practo.exception.BookingException;
import com.practo.payload.BookingDto;
import com.practo.repository.BookingRepository;
import com.practo.repository.ConsultationTimeRepository;
import com.practo.repository.DoctorRepository;
import com.practo.service.BookingService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl implements BookingService {

    private BookingRepository bookingRepository;
    private ConsultationTimeRepository consultationTimeRepository;
    private ModelMapper mapper;
    private DoctorRepository doctorRepository;
    private TwilioSmsService twilioSmsService;

    public BookingServiceImpl(BookingRepository bookingRepository, ConsultationTimeRepository consultationTimeRepository, ModelMapper mapper, DoctorRepository doctorRepository, TwilioSmsService twilioSmsService) {
        this.bookingRepository = bookingRepository;
        this.consultationTimeRepository = consultationTimeRepository;
        this.mapper = mapper;
        this.doctorRepository = doctorRepository;
        this.twilioSmsService = twilioSmsService;
    }

    @Override
    public BookingDto createBooking(long doctorId, User user, BookingDto dto) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(
                ()->new BookingException("Doctor not exist")
        );
        ConsultationTime consultationTime = consultationTimeRepository.findByDoctorAndDateAndTimeAndStatus(doctorId, dto.getDate(), dto.getTime(), "AVAILABLE").orElseThrow(
                ()->new BookingException("ConsultationTime is not available")
        );
        Booking booking = mapper.map(dto, Booking.class);
        booking.setPatient(user.getPatient());
        booking.setDoctor(doctor);
        Booking save = bookingRepository.save(booking);
        String ms = twilioSmsService.sendSms(user.getMobile(), "Booking is successful");
        System.out.println(ms);
        consultationTime.setStatus("BOOKED");
        consultationTimeRepository.save(consultationTime);
        return mapper.map(save,BookingDto.class);
    }
}
