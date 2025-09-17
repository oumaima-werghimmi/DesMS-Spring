package ma.enset.orderservice.restClients;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ma.enset.orderservice.model.Product;

import java.util.List;

@FeignClient(url = "http://localhost:8081", name = "INVENTORY-SERVICE")
public interface InventoryRestClient {
    @GetMapping("/api/products")
    public List<Product> getAllProducts();

    @GetMapping("/api/products/{id}")
    public Product getProductById(@PathVariable String id);
}

