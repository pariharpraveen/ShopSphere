package com.example.shopSphere.dto;

public record LoginResponseDto(String message, UserDto user, String jwtToken) {
}
