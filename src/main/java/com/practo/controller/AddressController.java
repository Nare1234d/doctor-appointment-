package com.practo.controller;


import com.practo.entity.User;
import com.practo.payload.AddressDto;
import com.practo.service.AddressService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
public class AddressController {

    private AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping("/addAddress")
    public ResponseEntity<AddressDto>addAddress(@RequestBody AddressDto dto,
                                                @AuthenticationPrincipal User user){
        AddressDto savedAddress = addressService.addAddress(dto, user);
        return new ResponseEntity<>(savedAddress, HttpStatus.CREATED);
    }

}
