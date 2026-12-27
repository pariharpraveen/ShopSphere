package com.example.shopSphere.service;



import com.example.shopSphere.dto.PaymentIntentRequestDto;
import com.example.shopSphere.dto.PaymentIntentResponseDto;

public interface IPaymentService {

    PaymentIntentResponseDto createPaymentIntent(PaymentIntentRequestDto requestDto);
}
