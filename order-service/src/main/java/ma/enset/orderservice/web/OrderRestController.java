package ma.enset.orderservice.web;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;
import ma.enset.orderservice.entities.Order;
import ma.enset.orderservice.repositories.OrderRepository;
import ma.enset.orderservice.restClients.InventoryRestClient;

@RestController
@RequestMapping("/api/")
public class OrderRestController {
    private OrderRepository orderRepository;
    private InventoryRestClient inventoryRestClient;

    public OrderRestController(OrderRepository orderRepository, InventoryRestClient inventoryRestClient) {
        this.orderRepository = orderRepository;
        this.inventoryRestClient = inventoryRestClient;
    }
    @GetMapping("/orders")
    @PreAuthorize("hasAuthority('USER')")
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/orders/{id}")
    @PreAuthorize("hasAuthority('USER')")
    public Order getOrderById(@PathVariable String id) {
        Order order = orderRepository.findById(id).get();
        order.getProductItems().forEach(productItem -> {
            productItem.setProduct(inventoryRestClient.getProductById(productItem.getProductId()));
        });
        return order;
    }
    
    @GetMapping("/auth")
    public String auth() {
        return "Auth OK";
    }
    
    
    @PostMapping("/orders")
    @PreAuthorize("hasAuthority('USER')")
    @Transactional
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        // Si la date n'existe pas dans le JSON, on la fixe ici
        if (order.getDate() == null) {
            order.setDate(LocalDate.now());
        }

        // Attacher chaque ProductItem à sa commande (ordre)
        if (order.getProductItems() != null) {
            order.getProductItems().forEach(item -> item.setOrder(order));
        }

        Order savedOrder = orderRepository.save(order);
        return ResponseEntity.ok(savedOrder);
    }

}

