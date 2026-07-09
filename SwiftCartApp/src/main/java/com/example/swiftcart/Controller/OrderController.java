package com.example.swiftcart.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.*;
import com.example.swiftcart.service.OrderService;
import jakarta.validation.Valid;

@RestController @RequestMapping("/api/orders") @CrossOrigin(origins = "*")
public class OrderController {
    private final OrderService serv;
    @Autowired public OrderController(OrderService serv) { this.serv = serv; }

    @PostMapping public ResponseEntity<ApiResponseDTO<OrderResponseDTO>> place(@Valid @RequestBody PlaceOrderRequestDTO dto) {
        return new ResponseEntity<>(ApiResponseDTO.success("Order placed", serv.placeOrder(dto)), HttpStatus.CREATED);
    }
    @GetMapping("/{id}") public ResponseEntity<ApiResponseDTO<OrderResponseDTO>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(serv.getOrderById(id)));
    }
    @GetMapping("/user/{uid}") public ResponseEntity<ApiResponseDTO<List<OrderResponseDTO>>> getByUser(@PathVariable Long uid) {
        return ResponseEntity.ok(ApiResponseDTO.success(serv.getOrdersByUserId(uid)));
    }
    @GetMapping public ResponseEntity<ApiResponseDTO<PageResponseDTO<OrderResponseDTO>>> getPage(
            @RequestParam(defaultValue="0") int p, @RequestParam(defaultValue="10") int s, @RequestParam(defaultValue="orderDate") String sb, @RequestParam(defaultValue="desc") String sd) {
        return ResponseEntity.ok(ApiResponseDTO.success(serv.getAllOrdersPaginated(p, s, sb, sd)));
    }
    @PatchMapping("/{id}/status") public ResponseEntity<ApiResponseDTO<OrderResponseDTO>> status(@PathVariable Long id, @RequestBody UpdateOrderRequestDTO dto) {
        return ResponseEntity.ok(ApiResponseDTO.success("Status updated", serv.updateOrderStatus(id, dto)));
    }
}