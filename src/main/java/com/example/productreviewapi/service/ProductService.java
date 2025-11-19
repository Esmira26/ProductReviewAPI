package com.example.productreviewapi.service;

import com.example.productreviewapi.dto.ProductRequest;
import com.example.productreviewapi.dto.ProductResponse;
import com.example.productreviewapi.exception.ProductAlreadyExistsException;
import com.example.productreviewapi.exception.ProductNotFoundException;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    void deleteProduct(Long id) throws ProductNotFoundException;
    Page<ProductResponse> findAllProducts(int page, int size, String sortBy, String direction);
    ProductResponse updateProduct(Long id, ProductRequest productRequest) throws ProductNotFoundException;
    ProductResponse createProduct(ProductRequest productRequest) throws ProductAlreadyExistsException;
    ProductResponse getProductId(Long id) throws ProductNotFoundException;
    List<ProductResponse> getLowStockProducts(int limit);
    List<ProductResponse> searchProducts(Boolean active, Integer maxStock);
}
