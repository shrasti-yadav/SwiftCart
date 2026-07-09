package com.example.swiftcart.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.*;
import com.example.swiftcart.service.ProductService;
import jakarta.validation.Valid;

@RestController @RequestMapping("/api/products") @CrossOrigin(origins = "*")
public class ProductController {
    private final ProductService serv;
    @Autowired public ProductController(ProductService serv) { this.serv = serv; }

    @PostMapping public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> create(@Valid @RequestBody ProductRequestDTO dto) {
        return new ResponseEntity<>(ApiResponseDTO.success("Product created", serv.createProduct(dto)), HttpStatus.CREATED);
    }
    @GetMapping("/{id}") public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseDTO.success(serv.getProductById(id)));
    }
    @GetMapping public ResponseEntity<ApiResponseDTO<List<ProductResponseDTO>>> getAll() {
        return ResponseEntity.ok(ApiResponseDTO.success(serv.getAllProducts()));
    }
    @GetMapping("/paginated") public ResponseEntity<ApiResponseDTO<PageResponseDTO<ProductResponseDTO>>> getPage(
            @RequestParam(defaultValue="0") int p, @RequestParam(defaultValue="10") int s, @RequestParam(defaultValue="id") String sb, @RequestParam(defaultValue="asc") String sd) {
        return ResponseEntity.ok(ApiResponseDTO.success(serv.getAllProductsPaginated(p, s, sb, sd)));
    }
    @PatchMapping("/{id}") public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> update(@PathVariable Long id, @RequestBody UpdateProductRequestDTO dto) {
        return ResponseEntity.ok(ApiResponseDTO.success("Updated", serv.updateProduct(id, dto)));
    }
    @PatchMapping("/{id}/stock") public ResponseEntity<ApiResponseDTO<String>> stock(@PathVariable Long id, @RequestParam Integer q) {
        serv.updateStock(id, q);
        return ResponseEntity.ok(ApiResponseDTO.success("Stock updated"));
    }
}