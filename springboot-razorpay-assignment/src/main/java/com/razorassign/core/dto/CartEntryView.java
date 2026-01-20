package com.razorassign.core.dto;

public class CartEntryView {

    private String id;
    private String userId;
    private String productId;
    private int quantity;
    private ProductSlimView product;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ProductSlimView getProduct() {
        return product;
    }

    public void setProduct(ProductSlimView product) {
        this.product = product;
    }

    public static class ProductSlimView {
        private String id;
        private String name;
        private java.math.BigDecimal price;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public java.math.BigDecimal getPrice() {
            return price;
        }

        public void setPrice(java.math.BigDecimal price) {
            this.price = price;
        }
    }
}
