package com.example.shopSphere.dto;

import java.math.BigDecimal;

public record OrderItemResponseDto(String productName, Integer quantity,
                                  BigDecimal price, String imageUrl) {
}
