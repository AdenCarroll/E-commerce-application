package Fusion.Internship.DTO;

import java.math.BigDecimal;

public class CartItemResponseDTO {

    private Long productId;
    private String productName;
    private BigDecimal price;
    private long quantity;

    public CartItemResponseDTO() {
    }

    public CartItemResponseDTO(Long productId, String productName, BigDecimal price, long quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId; 
    }

    public void setProductId(Long productId) {
        this.productId = productId; 
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
