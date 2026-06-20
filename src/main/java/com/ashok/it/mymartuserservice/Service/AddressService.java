package com.ashok.it.mymartuserservice.Service;

import com.ashok.it.mymartuserservice.Dto.AddressRequestDto;
import com.ashok.it.mymartuserservice.Dto.AddressResponseDto;

import java.util.List;

public interface AddressService {

    AddressResponseDto createAddress(AddressRequestDto addressRequestDto);

    AddressResponseDto getAddressById(Long id);

    List<AddressResponseDto> getAddressesByUserId(Long userId);

    List<AddressResponseDto> getAllAddresses();

    AddressResponseDto updateAddress(Long id, AddressRequestDto addressRequestDto);

    void deleteAddress(Long id);
}
