package com.practo.payload;


import com.practo.entity.User;
import lombok.Data;

@Data
public class AddressDto {
    private Long id;
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private User user;
}
