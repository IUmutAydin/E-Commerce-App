package com.founder.ecommerce.service;

import com.founder.ecommerce.category.Category;
import com.founder.ecommerce.exception.OutOfStockException;
import com.founder.ecommerce.product.*;
import com.founder.ecommerce.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    public Integer createProduct(ProductRequest request) {
        var product = productRepository.save(productMapper.toProduct(request));

        return product.getId();
    }

    public ProductResponse getProductByID(Integer productID) {
        return productMapper.toProductResponse(
                productRepository.findById(productID)
                        .orElseThrow(() -> new EntityNotFoundException())
        );
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll(Sort.by("name"))
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    public void updateProduct(ProductRequest request) {
        var product = productRepository.findById(
                        request.productID()).orElseThrow(() -> new EntityNotFoundException("Product not found " + request.productID())
                );

        mergeProduct(request, product);

        productRepository.save(product);
    }

    public void deleteProduct(Integer productID) {
        productRepository.findById(productID).orElseThrow(() -> new EntityNotFoundException("Product not found " + productID));

        productRepository.deleteById(productID);
    }

    public List<PurchaseProductResponse> purchaseProducts(List<PurchaseProductRequest> request) {
        var productIDList = request.stream()
                .map(ppr -> ppr.productID())
                .toList();


        var existingProductList = productRepository.findAllByIdInOrderById(productIDList);

        var productMap = existingProductList.stream()
                .collect(Collectors.toMap(Product::getId, product -> product));

        var purchaseProductResponseList = new ArrayList<PurchaseProductResponse>();

        request.stream()
                .forEach(ppr -> {
                    var product = productMap.get(ppr.productID());

                    if(product != null) {
                        if(product.getAvailableQuantity() >= ppr.quantity()) {
                            product.setAvailableQuantity(product.getAvailableQuantity() - ppr.quantity());
                            productRepository.save(product);
                            purchaseProductResponseList.add(productMapper.toPurchaseProductResponse(product, ppr.quantity()));
                        } else {
                            throw new OutOfStockException("Out of stock " + product.getId());
                        }
                    }
                });

        return purchaseProductResponseList;
    }

    private void mergeProduct(ProductRequest request, Product product) {
        product.setName(request.name());
        product.setDescription(request.description());
        product.setAvailableQuantity(request.availableQuantity());
        product.setPrice(request.price());
        product.setCategory(Category.builder()
                .id(request.categoryID())
                .build()
        );
    }
}
