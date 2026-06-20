package com.ashok.it.mymartuserservice.impl;

import com.ashok.it.mymartuserservice.Dto.AddressRequestDto;
import com.ashok.it.mymartuserservice.Dto.AddressResponseDto;
import com.ashok.it.mymartuserservice.Entity.Address;
import com.ashok.it.mymartuserservice.Entity.User;
import com.ashok.it.mymartuserservice.Repository.AddressRepository;
import com.ashok.it.mymartuserservice.Repository.UserRepository;
import com.ashok.it.mymartuserservice.Service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    @Override
    public AddressResponseDto createAddress(AddressRequestDto addressRequestDto) {
        User user = userRepository.findById(addressRequestDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + addressRequestDto.getUserId()));

        Address address = new Address();
        address.setUser(user);
        address.setAddressLine1(addressRequestDto.getAddressLine1());
        address.setAddressLine2(addressRequestDto.getAddressLine2());
        address.setCity(addressRequestDto.getCity());
        address.setState(addressRequestDto.getState());
        address.setCountry(addressRequestDto.getCountry());
        address.setPincode(addressRequestDto.getPincode());

        Address savedAddress = addressRepository.save(address);
        return convertToResponseDto(savedAddress);
    }

    @Override
    public AddressResponseDto getAddressById(Long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
        return convertToResponseDto(address);
    }

    @Override
    public List<AddressResponseDto> getAddressesByUserId(Long userId) {
        List<Address> addresses = addressRepository.findByUserId(userId);
        return addresses.stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AddressResponseDto> getAllAddresses() {
        List<Address> addresses = addressRepository.findAll();
        return addresses.stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public AddressResponseDto updateAddress(Long id, AddressRequestDto addressRequestDto) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));

        if (addressRequestDto.getUserId() != null && !addressRequestDto.getUserId().equals(address.getUser().getId())) {
            User user = userRepository.findById(addressRequestDto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + addressRequestDto.getUserId()));
            address.setUser(user);
        }

        if (addressRequestDto.getAddressLine1() != null) {
            address.setAddressLine1(addressRequestDto.getAddressLine1());
        }
        if (addressRequestDto.getAddressLine2() != null) {
            address.setAddressLine2(addressRequestDto.getAddressLine2());
        }
        if (addressRequestDto.getCity() != null) {
            address.setCity(addressRequestDto.getCity());
        }
        if (addressRequestDto.getState() != null) {
            address.setState(addressRequestDto.getState());
        }
        if (addressRequestDto.getCountry() != null) {
            address.setCountry(addressRequestDto.getCountry());
        }
        if (addressRequestDto.getPincode() != null) {
            address.setPincode(addressRequestDto.getPincode());
        }

        Address updatedAddress = addressRepository.save(address);
        return convertToResponseDto(updatedAddress);
    }

    @Override
    public void deleteAddress(Long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
        addressRepository.delete(address);
    }

    private AddressResponseDto convertToResponseDto(Address address) {
        AddressResponseDto responseDto = new AddressResponseDto();
        responseDto.setId(address.getId());
        responseDto.setUserId(address.getUser().getId());
        responseDto.setAddressLine1(address.getAddressLine1());
        responseDto.setAddressLine2(address.getAddressLine2());
        responseDto.setCity(address.getCity());
        responseDto.setState(address.getState());
        responseDto.setCountry(address.getCountry());
        responseDto.setPincode(address.getPincode());
        return responseDto;
    }
}
