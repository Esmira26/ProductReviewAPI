package com.example.productreviewapi.service.impl;

import com.example.productreviewapi.dto.ProductRequest;
import com.example.productreviewapi.dto.ProductResponse;
import com.example.productreviewapi.exception.ProductAlreadyExistsException;
import com.example.productreviewapi.exception.ProductNotFoundException;
import com.example.productreviewapi.mapper.ProductMapper;
import com.example.productreviewapi.model.Product;
import com.example.productreviewapi.repository.ProductRepository;
import com.example.productreviewapi.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }


    @Override
    public void deleteProduct(Long id) throws ProductNotFoundException {
        Product productId = findProductId(id);
        productRepository.delete(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponse> findAllProducts(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return productRepository.findAll(pageable)
                .map(productMapper::toDto);
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) throws ProductNotFoundException {
        Product product = findProductId(id);
        productRepository.findByName(product.getName()).ifPresent(p ->{
            if (!p.getId().equals(id)){
                throw new ProductAlreadyExistsException("Product with name " + productRequest.getName() + " already exists");
            }
        });

        productMapper.updateProductFromRequest(productRequest, product);
        productRepository.save(product);
        return productMapper.toDto(product);
    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest productRequest) throws ProductAlreadyExistsException{
        productRepository.findByName(productRequest.getName()).ifPresent(p ->{
            throw new ProductAlreadyExistsException("Product with name " + productRequest.getName() + " already exists");
        });

        Product product = productMapper.toEntity(productRequest);
        productRepository.save(product);
        return productMapper.toDto(product);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductId(Long id) throws ProductNotFoundException {
        Product product = findProductId(id);
        return productMapper.toDto(product);
    }

    private Product findProductId(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with id " + id + " not found"));
    }

    public List<ProductResponse> getLowStockProducts(int limit){
        return productRepository.findByStockLessThan(limit)
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    public List<ProductResponse> searchProducts(Boolean active, Integer maxStock) {
        List<Product> products = productRepository.searchProducts(active, maxStock);
        return products.stream()
                .map(productMapper::toDto)
                .toList();
    }
}
