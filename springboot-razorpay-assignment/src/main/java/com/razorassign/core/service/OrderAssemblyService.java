package com.razorassign.core.service;

import com.razorassign.core.dto.OrderItemView;
import com.razorassign.core.dto.OrderView;
import com.razorassign.core.model.CartEntry;
import com.razorassign.core.model.PurchaseLine;
import com.razorassign.core.model.PurchaseOrder;
import com.razorassign.core.model.ShelfProduct;
import com.razorassign.core.model.enums.OrderStatus;
import com.razorassign.core.repository.CartEntryRepository;
import com.razorassign.core.repository.PurchaseLineRepository;
import com.razorassign.core.repository.PurchaseOrderRepository;
import com.razorassign.core.repository.ShelfProductRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderAssemblyService {

    private final CartEntryRepository cartRepo;
    private final ShelfProductRepository productRepo;
    private final PurchaseOrderRepository orderRepo;
    private final PurchaseLineRepository lineRepo;

    public OrderAssemblyService(
            CartEntryRepository cartRepo,
            ShelfProductRepository productRepo,
            PurchaseOrderRepository orderRepo,
            PurchaseLineRepository lineRepo
    ) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
        this.lineRepo = lineRepo;
    }

    @Transactional
    public OrderView createOrderFromCart(String userId) {
        List<CartEntry> cart = cartRepo.findByUserId(userId);
        if (cart.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cart is empty");
        }

        List<String> productIds = cart.stream().map(CartEntry::getProductId).toList();
        List<ShelfProduct> products = productRepo.findAllById(productIds);

        BigDecimal total = BigDecimal.ZERO;
        List<PurchaseLine> linesToSave = new ArrayList<>();
        List<OrderItemView> itemViews = new ArrayList<>();

        for (CartEntry entry : cart) {
            ShelfProduct product = products.stream()
                    .filter(p -> p.getId().equals(entry.getProductId()))
                    .findFirst()
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product missing: " + entry.getProductId()));

            if (entry.getQuantity() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid quantity for product: " + entry.getProductId());
            }

            if (product.getStock() < entry.getQuantity()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient stock for product: " + product.getName());
            }

            BigDecimal lineTotal = product.getPrice().multiply(BigDecimal.valueOf(entry.getQuantity()));
            total = total.add(lineTotal);

            PurchaseLine line = new PurchaseLine();
            line.setProductId(product.getId());
            line.setQuantity(entry.getQuantity());
            line.setPrice(product.getPrice());
            linesToSave.add(line);

            OrderItemView iv = new OrderItemView();
            iv.setProductId(product.getId());
            iv.setQuantity(entry.getQuantity());
            iv.setPrice(product.getPrice());
            itemViews.add(iv);
        }

        PurchaseOrder order = new PurchaseOrder();
        order.setUserId(userId);
        order.setTotalAmount(total);
        order.setStatus(OrderStatus.CREATED);
        PurchaseOrder savedOrder = orderRepo.save(order);

        for (PurchaseLine line : linesToSave) {
            line.setOrderId(savedOrder.getId());
        }
        lineRepo.saveAll(linesToSave);

        for (CartEntry entry : cart) {
            ShelfProduct product = products.stream().filter(p -> p.getId().equals(entry.getProductId())).findFirst().orElseThrow();
            product.setStock(product.getStock() - entry.getQuantity());
        }
        productRepo.saveAll(products);

        cartRepo.deleteByUserId(userId);

        OrderView view = new OrderView();
        view.setId(savedOrder.getId());
        view.setUserId(savedOrder.getUserId());
        view.setTotalAmount(savedOrder.getTotalAmount());
        view.setStatus(savedOrder.getStatus());
        view.setCreatedAt(savedOrder.getCreatedAt());
        view.setItems(itemViews);
        view.setPayment(null);
        return view;
    }
}
