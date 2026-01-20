package com.razorassign.core.mapper;

import com.razorassign.core.dto.NewProductInput;
import com.razorassign.core.dto.ProductView;
import com.razorassign.core.model.ShelfProduct;

public final class ProductMapper {

    private ProductMapper() {
    }

    public static ShelfProduct toNewEntity(NewProductInput input) {
        ShelfProduct product = new ShelfProduct();
        product.setName(input.getName());
        product.setDescription(input.getDescription());
        product.setPrice(input.getPrice());
        product.setStock(input.getStock());
        return product;
    }

    public static ProductView toView(ShelfProduct product) {
        ProductView view = new ProductView();
        view.setId(product.getId());
        view.setName(product.getName());
        view.setDescription(product.getDescription());
        view.setPrice(product.getPrice());
        view.setStock(product.getStock());
        return view;
    }
}
