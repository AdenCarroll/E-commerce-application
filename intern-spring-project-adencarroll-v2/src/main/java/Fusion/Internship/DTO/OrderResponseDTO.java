package Fusion.Internship.DTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class OrderResponseDTO {

    private UUID orderNumber;
    private BigDecimal orderTotal;
    private String orderStatus;
    private List<CartItemResponseDTO> cartItems;

    public OrderResponseDTO() { 
    }

    public OrderResponseDTO(UUID orderNumber, BigDecimal orderTotal, String orderStatus, List<CartItemResponseDTO> cartItems) {
        this.orderNumber = orderNumber;
        this.orderTotal = orderTotal;
        this.orderStatus = orderStatus;
        this.cartItems = cartItems;
    }

    public UUID getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(UUID orderNumber) {
        this.orderNumber = orderNumber;
    }

    public BigDecimal getOrderTotal() {
        return orderTotal;
    }

    public void setOrderTotal(BigDecimal orderTotal) {
        this.orderTotal = orderTotal;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public List<CartItemResponseDTO> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<CartItemResponseDTO> cartItems) {
        this.cartItems = cartItems;
    }
}
