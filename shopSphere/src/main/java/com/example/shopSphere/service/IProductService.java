package com.example.shopSphere.service;

import com.example.shopSphere.dto.ProductDto;

import java.util.List;

public interface IProductService {

    List<ProductDto> getProducts();
}