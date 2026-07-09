package com.example.swiftcart.service;
import java.util.List;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.*;

public interface OrderService {
    OrderResponseDTO placeOrder(PlaceOrderRequestDTO dto);
    OrderResponseDTO getOrderById(Long id);
    OrderResponseDTO getOrderByOrderNumber(String num);
    List<OrderResponseDTO> getOrdersByUserId(Long uid);
    PageResponseDTO<OrderResponseDTO> getAllOrdersPaginated(int p, int s, String sb, String sd);
    List<OrderResponseDTO> getOrdersByStatus(String status);
    OrderResponseDTO updateOrderStatus(Long id, UpdateOrderRequestDTO dto);
    OrderResponseDTO cancelOrder(Long id, String reason);
    PageResponseDTO<OrderResponseDTO> searchOrders(String k, int p, int s);
}