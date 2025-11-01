package com.practo.controller;

import com.practo.entity.User;
import com.practo.payload.DoctorDto;
import com.practo.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/doctor")
public class DoctorController {

    private DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PutMapping("/update")
    public ResponseEntity<DoctorDto> updateDoctorDetails(@RequestBody DoctorDto dto,
                                                         @RequestParam long addressId,
                                                         @RequestParam long specialization_id,
                                                         @AuthenticationPrincipal User user){
        DoctorDto doctorDto = doctorService.updateDoctorDetails(dto, addressId, specialization_id, user);
        return new ResponseEntity<>(doctorDto, HttpStatus.OK);
    }

    @PreAuthorize("hasRole('Doctor')")
    @GetMapping("/getById")
    public ResponseEntity<DoctorDto> getDoctorById(@RequestParam long doctorId,
                                                   @AuthenticationPrincipal User user){
        DoctorDto doctorById = doctorService.getDoctorById(doctorId, user);
        return new ResponseEntity<>(doctorById,HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteDoctor(@RequestParam long doctorId,
                                                  @AuthenticationPrincipal User user){
        doctorService.deleteDoctor(doctorId,user);
        return new ResponseEntity<>("Record is deleted",HttpStatus.OK);
    }

    @PreAuthorize("hasRole('Admin')")
    @GetMapping("/getAllDoctorDetails")
    public ResponseEntity<List<DoctorDto>> getAllDoctors(
            @AuthenticationPrincipal User user,
            @RequestParam(value = "pageNo",defaultValue = "0",required = false)int pageNo,
            @RequestParam(value = "pageSize",defaultValue = "3",required = false)int pageSize,
            @RequestParam(value = "sortBy",defaultValue = "id",required = false)String sortBy,
            @RequestParam(value = "sortDir",defaultValue = "id",required = false)String sortDir

            ){
        List<DoctorDto> allDoctors = doctorService.getAllDoctors(user, pageNo, pageSize, sortBy, sortDir);
        return new ResponseEntity<>(allDoctors,HttpStatus.OK);
    }


}
