package ma.enset.orderservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.enset.orderservice.entities.ProductItem;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
