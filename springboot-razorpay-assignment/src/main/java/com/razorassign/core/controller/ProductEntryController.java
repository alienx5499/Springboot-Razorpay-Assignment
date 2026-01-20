package com.razorassign.core.controller;

import com.razorassign.core.dto.NewProductInput;
import com.razorassign.core.dto.ProductView;
import com.razorassign.core.service.ProductFlowService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductEntryController {

    private final ProductFlowService productFlowService;

    public ProductEntryController(ProductFlowService productFlowService) {
        this.productFlowService = productFlowService;
    }

    @PostMapping
    public ResponseEntity<ProductView> createProduct(@Valid @RequestBody NewProductInput input) {
        ProductView created = productFlowService.createProduct(input);
        return ResponseEntity
                .created(URI.create("/api/products/" + created.getId()))
                .body(created);
    }

    @GetMapping
    public List<ProductView> getProducts() {
        return productFlowService.listProducts();
    }
}
