package com.practo.controller;

import com.practo.entity.User;
import com.practo.payload.PatientDto;
import com.practo.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patient")
public class PatientController {

   private PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PutMapping("/update")
    public ResponseEntity<PatientDto> updatePatient(@RequestBody PatientDto dto,
                                                    @RequestParam long addressId,
                                                    @AuthenticationPrincipal User user){
        PatientDto updatedPatient = patientService.updatePatient(dto, addressId, user);
        return new ResponseEntity<>(updatedPatient, HttpStatus.OK);
    }
}
