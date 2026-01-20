package com.razorassign.core.service;

import com.razorassign.core.dto.NewProductInput;
import com.razorassign.core.dto.ProductView;
import com.razorassign.core.mapper.ProductMapper;
import com.razorassign.core.model.ShelfProduct;
import com.razorassign.core.repository.ShelfProductRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductFlowService {

    private final ShelfProductRepository productRepository;

    public ProductFlowService(ShelfProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductView createProduct(NewProductInput input) {
        ShelfProduct entity = ProductMapper.toNewEntity(input);
        ShelfProduct saved = productRepository.save(entity);
        return ProductMapper.toView(saved);
    }

    @Transactional(readOnly = true)
    public List<ProductView> listProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toView)
                .collect(Collectors.toList());
    }
}
