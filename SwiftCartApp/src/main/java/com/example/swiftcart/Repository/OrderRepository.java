package com.example.swiftcart.Repository;
import com.example.swiftcart.Entity.Order;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderNumber(String orderNumber);
    List<Order> findByUserId(Long userId);
    List<Order> findByStatus(String status);
    @Query("SELECT o FROM Order o WHERE o.orderNumber LIKE %?1% OR o.status LIKE %?1%")
    Page<Order> searchOrders(String keyword, Pageable pageable);
}