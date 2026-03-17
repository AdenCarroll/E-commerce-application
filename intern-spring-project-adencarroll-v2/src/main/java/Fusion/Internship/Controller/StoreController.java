package Fusion.Internship.Controller;

import Fusion.Internship.DTO.OrderResponseDTO;
import Fusion.Internship.DTO.SubmitCartRequestDTO;
import Fusion.Internship.Entities.Product;
import Fusion.Internship.Entities.ProductImage;
import Fusion.Internship.Repository.ProductRepository;
import Fusion.Internship.Service.StoreService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/store")
public class StoreController {

    @Autowired
    private StoreService storeService;

    private final ProductRepository productRepository;

    public StoreController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @GetMapping("/retrieveProducts")
    public ResponseEntity<List<Product>> retrieveProducts() {
        List<Product> allProducts = storeService.retrieveProducts();
        return ResponseEntity.ok(allProducts);
    }
    


    @PostMapping("/createProduct")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        if (product.getImages() != null) {
            for (ProductImage image : product.getImages()) {
                image.setProduct(product);
            }
        }
        Product saved = productRepository.save(product);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/deleteProduct/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        storeService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }

    @PostMapping("/submitOrder")
    public ResponseEntity<OrderResponseDTO> submitOrder(@RequestBody SubmitCartRequestDTO submitCartRequestDTO) {
        return storeService.submitCart(submitCartRequestDTO);
    }

}