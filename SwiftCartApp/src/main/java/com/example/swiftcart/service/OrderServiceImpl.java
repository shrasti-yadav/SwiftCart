package com.example.swiftcart.service;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.swiftcart.Entity.*;
import com.example.swiftcart.Exception.ResourceNotFoundException;
import com.example.swiftcart.Repository.*;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.*;

@Service @Transactional
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    @Autowired public OrderServiceImpl(OrderRepository orderRepo, UserRepository userRepo) {
        this.orderRepo = orderRepo; this.userRepo = userRepo;
    }

    private OrderResponseDTO mapToDTO(Order o) {
        return OrderResponseDTO.builder().id(o.getId()).orderNumber(o.getOrderNumber()).orderDate(o.getOrderDate()).totalAmount(o.getTotalAmount()).status(o.getStatus()).userId(o.getUser().getId()).build();
    }

    private PageResponseDTO<OrderResponseDTO> mapToPage(Page<Order> page) {
        List<OrderResponseDTO> content = page.getContent().stream().map(this::mapToDTO).collect(Collectors.toList());
        return PageResponseDTO.<OrderResponseDTO>builder().content(content).pageNumber(page.getNumber()).pageSize(page.getSize()).totalElements(page.getTotalElements()).totalPages(page.getTotalPages()).first(page.isFirst()).last(page.isLast()).hasNext(page.hasNext()).hasPrevious(page.hasPrevious()).build();
    }

    @Override public OrderResponseDTO placeOrder(PlaceOrderRequestDTO dto) {
        User u = userRepo.findById(dto.getUserId()).orElseThrow(() -> new ResourceNotFoundException("User", "id", dto.getUserId()));
        Order o = Order.builder().user(u).orderNumber("ORD-"+System.currentTimeMillis()).status("PENDING").totalAmount(0.0).build();
        return mapToDTO(orderRepo.save(o));
    }
    @Override public OrderResponseDTO getOrderById(Long id) { return mapToDTO(orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id))); }
    @Override public OrderResponseDTO getOrderByOrderNumber(String n) { return mapToDTO(orderRepo.findByOrderNumber(n).orElseThrow(() -> new ResourceNotFoundException("Order", "num", n))); }
    @Override public List<OrderResponseDTO> getOrdersByUserId(Long uid) { return orderRepo.findByUserId(uid).stream().map(this::mapToDTO).collect(Collectors.toList()); }
    @Override public PageResponseDTO<OrderResponseDTO> getAllOrdersPaginated(int p, int s, String sb, String sd) {
        Sort sort = sd.equalsIgnoreCase("desc") ? Sort.by(sb).descending() : Sort.by(sb).ascending();
        return mapToPage(orderRepo.findAll(PageRequest.of(p, s, sort)));
    }
    @Override public List<OrderResponseDTO> getOrdersByStatus(String st) { return orderRepo.findByStatus(st).stream().map(this::mapToDTO).collect(Collectors.toList()); }
    @Override public OrderResponseDTO updateOrderStatus(Long id, UpdateOrderRequestDTO dto) {
        Order o = orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        if(dto.getStatus() != null) o.setStatus(dto.getStatus());
        return mapToDTO(orderRepo.save(o));
    }
    @Override public OrderResponseDTO cancelOrder(Long id, String r) {
        Order o = orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
        o.setStatus("CANCELLED");
        return mapToDTO(orderRepo.save(o));
    }
    @Override public PageResponseDTO<OrderResponseDTO> searchOrders(String k, int p, int s) { return mapToPage(orderRepo.searchOrders(k, PageRequest.of(p, s))); }
}