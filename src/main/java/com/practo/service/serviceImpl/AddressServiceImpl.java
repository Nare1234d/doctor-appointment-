package com.practo.service.serviceImpl;

import com.practo.entity.Address;
import com.practo.entity.User;
import com.practo.payload.AddressDto;
import com.practo.repository.AddressRepository;
import com.practo.service.AddressService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl implements AddressService {

    private AddressRepository addressRepository;
    private ModelMapper mapper;
    public AddressServiceImpl(AddressRepository addressRepository,ModelMapper mapper) {
        this.addressRepository = addressRepository;
        this.mapper = mapper;
    }

    @Override
    public AddressDto addAddress(AddressDto dto, User user) {
        Address address = mapper.map(dto, Address.class);
        address.setUser(user);
        Address save = addressRepository.save(address);
        return mapper.map(save,AddressDto.class);
    }
}
