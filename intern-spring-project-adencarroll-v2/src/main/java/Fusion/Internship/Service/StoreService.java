package Fusion.Internship.Service;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Fusion.Internship.DTO.CartItemResponseDTO;
import Fusion.Internship.DTO.OrderResponseDTO;
import Fusion.Internship.DTO.SubmitCartRequestDTO;
import Fusion.Internship.Entities.CartItem;
import Fusion.Internship.Entities.OrderStatus;
import Fusion.Internship.Entities.Orders;
import Fusion.Internship.Entities.Product;
import Fusion.Internship.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import Fusion.Internship.Repository.UserRepository;
import Fusion.Internship.Repository.CartItemRepository;
import Fusion.Internship.Repository.OrdersRepository;

import Fusion.Internship.Entities.User; 


@Service
public class StoreService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private OrdersRepository ordersRepository;


    public List<Product> retrieveProducts() {
        return productRepository.findAll();
    }

    @Transactional
    public void deleteProduct(Long productId) {
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(product);
    }

    @Transactional
    public ResponseEntity<OrderResponseDTO> submitCart(SubmitCartRequestDTO submitCartRequestDTO){
        User user = userRepository.getReferenceById(submitCartRequestDTO.getId());

        if(user.getOrders() == null){
            user.setOrders(new ArrayList<>());
        }

        List<Orders> allOrders = user.getOrders();

        Orders newOrder = new Orders();
        newOrder.setOrderStatus(OrderStatus.PENDING);
        newOrder.setOrderDate(new Date(System.currentTimeMillis()));
        newOrder.setCart(new ArrayList<>());
        newOrder.setOrderTotal(BigDecimal.ZERO);
        newOrder.setUser(user);

        for(CartItem item : submitCartRequestDTO.getCartItems()){
            Product product = productRepository.getReferenceById(item.getId());

            CartItem cartItem = new CartItem();
            cartItem.setProduct(product);
            cartItem.setQuantity(item.getQuantity());
            cartItem.setOrder(newOrder);
            cartItemRepository.save(cartItem);

            newOrder.getCart().add(cartItem);
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            newOrder.setOrderTotal(newOrder.getOrderTotal().add(itemTotal));
        }

        newOrder.setOrderStatus(OrderStatus.SUBMITTED);
        ordersRepository.save(newOrder);
        allOrders.add(newOrder);

        List<CartItemResponseDTO> cartItemDTOs = new ArrayList<>();
        for (CartItem item : newOrder.getCart()) {
            CartItemResponseDTO dto = new CartItemResponseDTO(
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getProduct().getPrice(),
                item.getQuantity()
            );
            cartItemDTOs.add(dto);
        }

        OrderResponseDTO responseDTO = new OrderResponseDTO(
            newOrder.getOrderNumber(),
            newOrder.getOrderTotal(),
            newOrder.getOrderStatus().name(),
            cartItemDTOs
        );
        
        System.out.println("Number of cart items: " + newOrder.getCart().size());

        return ResponseEntity.ok(responseDTO);
        
        
    }

}