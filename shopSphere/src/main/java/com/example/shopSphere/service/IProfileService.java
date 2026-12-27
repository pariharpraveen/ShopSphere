package com.example.shopSphere.service;


import com.example.shopSphere.dto.ProfileRequestDto;
import com.example.shopSphere.dto.ProfileResponseDto;

public interface IProfileService {

    ProfileResponseDto getProfile();

    ProfileResponseDto updateProfile(ProfileRequestDto profileRequestDto);
}