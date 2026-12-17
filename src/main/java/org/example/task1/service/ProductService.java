package org.example.task1.service;

import org.example.task1.dto.ProductDto;

import java.util.List;

public interface ProductService {

    ProductDto create(ProductDto productDto);

    List<ProductDto> getAll();

    ProductDto getById(Long id);

    List<ProductDto> getByCategoryId(Long categoryId);

    ProductDto update(Long id, ProductDto productDto);

    void delete(Long id);
}
