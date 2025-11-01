package com.practo.service;

import com.practo.entity.User;
import com.practo.payload.AddressDto;

public interface AddressService {
    AddressDto addAddress(AddressDto dto, User user);
}
