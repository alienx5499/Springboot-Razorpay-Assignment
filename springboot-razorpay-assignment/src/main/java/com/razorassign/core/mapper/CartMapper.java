package com.razorassign.core.mapper;

import com.razorassign.core.dto.CartEntryView;
import com.razorassign.core.dto.CartItemInput;
import com.razorassign.core.model.CartEntry;
import com.razorassign.core.model.ShelfProduct;

public final class CartMapper {

    private CartMapper() {
    }

    public static CartEntry toNewEntity(CartItemInput input) {
        CartEntry entry = new CartEntry();
        entry.setUserId(input.getUserId());
        entry.setProductId(input.getProductId());
        entry.setQuantity(input.getQuantity());
        return entry;
    }

    public static CartEntryView toView(CartEntry entry, ShelfProduct product) {
        CartEntryView view = new CartEntryView();
        view.setId(entry.getId());
        view.setUserId(entry.getUserId());
        view.setProductId(entry.getProductId());
        view.setQuantity(entry.getQuantity());

        if (product != null) {
            CartEntryView.ProductSlimView slim = new CartEntryView.ProductSlimView();
            slim.setId(product.getId());
            slim.setName(product.getName());
            slim.setPrice(product.getPrice());
            view.setProduct(slim);
        }

        return view;
    }
}
