package tech.project.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.project.inventory.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
    List<Order> findByStatus(String status);
    List<Order> findByUserIdAndStatus(Long userId, String status);
    List<Order> findByUserIdAndStatusOrderByOrderDateDesc(Long userId, String status);
    List<Order> findByUserIdOrderByOrderDateDesc(Long userId);
}