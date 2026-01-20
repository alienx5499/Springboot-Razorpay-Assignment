package com.razorassign.core.service;

import com.razorassign.core.dto.CartEntryView;
import com.razorassign.core.dto.CartItemInput;
import com.razorassign.core.mapper.CartMapper;
import com.razorassign.core.model.CartEntry;
import com.razorassign.core.model.ShelfProduct;
import com.razorassign.core.repository.CartEntryRepository;
import com.razorassign.core.repository.ShelfProductRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CartFlowService {

    private final CartEntryRepository cartRepo;
    private final ShelfProductRepository productRepo;

    public CartFlowService(CartEntryRepository cartRepo, ShelfProductRepository productRepo) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
    }

    @Transactional
    public CartEntryView addToCart(CartItemInput input) {
        ShelfProduct product = productRepo.findById(input.getProductId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        Optional<CartEntry> existing = cartRepo.findByUserIdAndProductId(input.getUserId(), input.getProductId());
        CartEntry entry = existing.orElseGet(() -> CartMapper.toNewEntity(input));
        int newQty = existing.map(CartEntry::getQuantity).orElse(0) + input.getQuantity();
        entry.setQuantity(newQty);
        CartEntry saved = cartRepo.save(entry);
        return CartMapper.toView(saved, product);
    }

    @Transactional(readOnly = true)
    public List<CartEntryView> getCart(String userId) {
        List<CartEntry> entries = cartRepo.findByUserId(userId);
        List<String> productIds = entries.stream().map(CartEntry::getProductId).toList();
        List<ShelfProduct> products = productRepo.findAllById(productIds);
        return entries.stream()
                .map(entry -> CartMapper.toView(entry, products.stream()
                        .filter(p -> p.getId().equals(entry.getProductId()))
                        .findFirst()
                        .orElse(null)))
                .collect(Collectors.toList());
    }

    @Transactional
    public void clearCart(String userId) {
        cartRepo.deleteByUserId(userId);
    }
}
