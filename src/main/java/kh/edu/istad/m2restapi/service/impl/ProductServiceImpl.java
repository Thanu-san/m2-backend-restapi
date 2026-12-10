package kh.edu.istad.m2restapi.service.impl;

import kh.edu.istad.m2restapi.dto.ProductResponse;
import kh.edu.istad.m2restapi.mapper.ProductMapper;
import kh.edu.istad.m2restapi.repository.ProductRepository;
import kh.edu.istad.m2restapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findAvailableProduct(Boolean isAvailable, Integer quantity) {
        return productRepository.findAvailableProduct(isAvailable, quantity)
                .stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }
}
