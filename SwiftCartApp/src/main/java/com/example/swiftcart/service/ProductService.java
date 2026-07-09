package com.example.swiftcart.service;
import java.util.List;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.*;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO dto);
    ProductResponseDTO getProductById(Long id);
    ProductResponseDTO getProductBySku(String sku);
    List<ProductResponseDTO> getAllProducts();
    PageResponseDTO<ProductResponseDTO> getAllProductsPaginated(int page, int size, String sortBy, String sortDir);
    List<ProductResponseDTO> getAvailableProducts();
    List<ProductResponseDTO> getProductsByCategory(String category);
    List<ProductResponseDTO> getProductsByPriceRange(double min, double max);
    PageResponseDTO<ProductResponseDTO> searchProducts(String keyword, int page, int size);
    ProductResponseDTO updateProduct(Long id, UpdateProductRequestDTO dto);
    void updateStock(Long id, Integer quantity);
    List<ProductResponseDTO> getLowStockProducts(Integer threshold);
    boolean existsBySku(String sku);
}