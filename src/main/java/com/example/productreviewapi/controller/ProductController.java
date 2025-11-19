package com.example.productreviewapi.controller;

import com.example.productreviewapi.dto.ProductRequest;
import com.example.productreviewapi.dto.ProductResponse;
import com.example.productreviewapi.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Yeni product yaratmaq", description = "Yeni bir product yaradır.")
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        ProductResponse product = productService.createProduct(productRequest);
        return new ResponseEntity<>(product,HttpStatus.CREATED);
    }

    @Operation(summary = "Product ID ilə tapmaq", description = "Verilən ID-yə əsasən product məlumatını qaytarır.")
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductId(@PathVariable Long id) {
        ProductResponse productId = productService.getProductId(id);
        return new ResponseEntity<>(productId,HttpStatus.OK);
    }

    @Operation(summary = "Bütün productlari gətirmək", description = "Bütün productlarin siyahısını qaytarır.")
    @GetMapping
    public ResponseEntity<Page<ProductResponse>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ){
        return ResponseEntity.ok(productService.findAllProducts(page, size, sortBy, direction));
    }

    @Operation(summary = "Product məlumatını yeniləmək", description = "Verilən ID-yə əsasən product məlumatını yeniləyir.")
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequest productRequest) {
        ProductResponse product = productService.updateProduct(id, productRequest);
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @Operation(summary = "Product silmək", description = "Verilən ID-yə əsasən product məlumatını silir.")
    @DeleteMapping("/{id}")
    public ResponseEntity<ProductResponse> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Operation(summary = "Aşağı stoklu productlar", description = "Verilən limitdən aşağı olan productlar")
    @GetMapping("/stock")
    public ResponseEntity<List<ProductResponse>> lowStockProduct(@RequestParam int limit){
        return new ResponseEntity<>(productService.getLowStockProducts(limit), HttpStatus.OK);
    }

    @Operation(summary = "Active ve stock-a görə axtarış", description = "Verilən active ve stock -a uyğun productlar")
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProduct(
            @RequestParam Boolean active,
            @RequestParam(required = false) Integer maxStock){
        return new ResponseEntity<>(productService.searchProducts(active, maxStock), HttpStatus.OK);
    }
}
