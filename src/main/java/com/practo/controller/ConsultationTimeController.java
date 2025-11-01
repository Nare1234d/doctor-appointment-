package com.practo.controller;


import com.practo.entity.User;
import com.practo.payload.ConsultationTimeDto;
import com.practo.service.ConsultationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/consultation")
public class ConsultationTimeController {

    private ConsultationService consultationService;

    public ConsultationTimeController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }
    //only doctor can access
    @PostMapping
    public ResponseEntity<ConsultationTimeDto> addConsultationTime(
            @RequestBody ConsultationTimeDto dto,
            @AuthenticationPrincipal User user
            ){
        ConsultationTimeDto savedConsulatation = consultationService.addConsultationTime(dto, user);
        return new ResponseEntity<>(savedConsulatation, HttpStatus.CREATED);
    }
    //for patient
    @GetMapping("/getAllAvailable")
    public ResponseEntity<List<ConsultationTimeDto>> getAllAvailable(@RequestParam long doctorId,
                                                               @AuthenticationPrincipal User user){
        List<ConsultationTimeDto> allAvailable = consultationService.getAllAvailable(doctorId, user);
        return new ResponseEntity<>(allAvailable,HttpStatus.OK);
    }
    //get only by doctor
    //check his booking
    @GetMapping("/getByDoctorId")
    public ResponseEntity<List<ConsultationTimeDto>> getConsultationByDoctorId(@AuthenticationPrincipal User user){
        List<ConsultationTimeDto> consultationByDoctorId = consultationService.getConsultationByDoctorId(user);
        return new ResponseEntity<>(consultationByDoctorId,HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<ConsultationTimeDto> updateConsultationTime(@AuthenticationPrincipal User user,
                                                                      @RequestBody ConsultationTimeDto dto){
        ConsultationTimeDto consultationTimeDto = consultationService.updateConsultationTime(user, dto);
        return new ResponseEntity<>(consultationTimeDto,HttpStatus.OK);
    }
}
