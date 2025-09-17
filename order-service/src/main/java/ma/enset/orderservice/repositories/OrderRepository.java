package ma.enset.orderservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.enset.orderservice.entities.Order;

public interface OrderRepository extends JpaRepository<Order, String> {
}

