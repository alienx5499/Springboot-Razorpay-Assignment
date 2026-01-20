package com.razorassign.core.controller;

import com.razorassign.core.dto.CartEntryView;
import com.razorassign.core.dto.CartItemInput;
import com.razorassign.core.service.CartFlowService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
public class CartEntryController {

    private final CartFlowService cartFlowService;

    public CartEntryController(CartFlowService cartFlowService) {
        this.cartFlowService = cartFlowService;
    }

    @PostMapping("/add")
    public CartEntryView addToCart(@Valid @RequestBody CartItemInput input) {
        return cartFlowService.addToCart(input);
    }

    @GetMapping("/{userId}")
    public List<CartEntryView> getCart(@PathVariable String userId) {
        return cartFlowService.getCart(userId);
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<Void> clearCart(@PathVariable String userId) {
        cartFlowService.clearCart(userId);
        return ResponseEntity.ok().build();
    }
}
