package com.founder.ecommerce.controller;

import com.founder.ecommerce.product.ProductRequest;
import com.founder.ecommerce.product.ProductResponse;
import com.founder.ecommerce.product.PurchaseProductRequest;
import com.founder.ecommerce.product.PurchaseProductResponse;
import com.founder.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("{product_id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable("product_id") Integer productID) {
        return ResponseEntity.ok(productService.getProductByID(productID));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping
    public ResponseEntity<Integer> createProduct(@RequestBody @Valid ProductRequest request) {
        return ResponseEntity.ok(productService.createProduct(request));
    }

    @PostMapping("purchase")
    public ResponseEntity<List<PurchaseProductResponse>> purchaseProduct(@RequestBody List<PurchaseProductRequest> request) {
        return ResponseEntity.ok(productService.purchaseProducts(request));
    }

    @PutMapping
    public ResponseEntity<Void> updateProduct(@RequestBody ProductRequest request) {
        productService.updateProduct(request);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{product_id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("product_id") Integer productID) {
        productService.deleteProduct(productID);

        return ResponseEntity.ok().build();
    }
}
