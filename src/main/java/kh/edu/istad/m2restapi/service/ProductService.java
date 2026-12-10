package kh.edu.istad.m2restapi.service;

import kh.edu.istad.m2restapi.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAvailableProduct(Boolean isAvailable, Integer quantity);
}
