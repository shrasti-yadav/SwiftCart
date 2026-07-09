package com.example.swiftcart.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.swiftcart.Entity.Product;
import com.example.swiftcart.Exception.*;
import com.example.swiftcart.Repository.ProductRepository;
import com.example.swiftcart.RequestDTO.*;
import com.example.swiftcart.ResponseDTO.*;

@Service 
@Transactional
public class ProductServiceimpl implements ProductService {

    private final ProductRepository repo;

    @Autowired 
    public ProductServiceimpl(ProductRepository repo) { 
        this.repo = repo; 
    }

    private ProductResponseDTO mapToDTO(Product p) {
        return ProductResponseDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .stockQuantity(p.getStockQuantity())
                .category(p.getCategory())
                .brand(p.getBrand())
                .imageUrl(p.getImageUrl())
                .sku(p.getSku())
                .isAvailable(p.getIsAvailable())
                .inStock(p.getStockQuantity() > 0)
                .build();
    }

    private PageResponseDTO<ProductResponseDTO> mapToPage(Page<Product> page) {
        List<ProductResponseDTO> content = page.getContent().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

        return PageResponseDTO.<ProductResponseDTO>builder()
                .content(content)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }

    @Override 
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        if (dto.getSku() != null && repo.existsBySku(dto.getSku())) {
            throw new DuplicateResourceException("Product", "sku", dto.getSku());
        }
        Product p = Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .stockQuantity(dto.getStockQuantity())
                .category(dto.getCategory())
                .brand(dto.getBrand())
                .imageUrl(dto.getImageUrl())
                .sku(dto.getSku())
                .isAvailable(dto.getIsAvailable() != null ? dto.getIsAvailable() : true)
                .build();
        return mapToDTO(repo.save(p));
    }

    @Override 
    public ProductResponseDTO getProductById(Long id) { 
        return mapToDTO(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", "id", id))); 
    }

    @Override 
    public ProductResponseDTO getProductBySku(String sku) { 
        return mapToDTO(repo.findBySku(sku).orElseThrow(() -> new ResourceNotFoundException("Product", "sku", sku))); 
    }

    @Override 
    public List<ProductResponseDTO> getAllProducts() { 
        return repo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList()); 
    }

    @Override 
    public PageResponseDTO<ProductResponseDTO> getAllProductsPaginated(int p, int s, String sb, String sd) {
        Sort sort = sd.equalsIgnoreCase("desc") ? Sort.by(sb).descending() : Sort.by(sb).ascending();
        return mapToPage(repo.findAll(PageRequest.of(p, s, sort)));
    }

    @Override 
    public List<ProductResponseDTO> getAvailableProducts() { 
        return repo.findByIsAvailableTrue().stream().map(this::mapToDTO).collect(Collectors.toList()); 
    }

    @Override 
    public List<ProductResponseDTO> getProductsByCategory(String c) { 
        return repo.findByCategoryIgnoreCase(c).stream().map(this::mapToDTO).collect(Collectors.toList()); 
    }

    @Override 
    public List<ProductResponseDTO> getProductsByPriceRange(double min, double max) { 
        return repo.findByPriceBetween(min, max).stream().map(this::mapToDTO).collect(Collectors.toList()); 
    }

    @Override 
    public PageResponseDTO<ProductResponseDTO> searchProducts(String k, int p, int s) { 
        return mapToPage(repo.searchProducts(k, PageRequest.of(p, s))); 
    }

    @Override 
    public ProductResponseDTO updateProduct(Long id, UpdateProductRequestDTO dto) {
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        if(dto.getName() != null) p.setName(dto.getName()); 
        if(dto.getDescription() != null) p.setDescription(dto.getDescription());
        if(dto.getPrice() != null) p.setPrice(dto.getPrice()); 
        if(dto.getStockQuantity() != null) p.setStockQuantity(dto.getStockQuantity());
        if(dto.getCategory() != null) p.setCategory(dto.getCategory()); 
        if(dto.getBrand() != null) p.setBrand(dto.getBrand());
        if(dto.getImageUrl() != null) p.setImageUrl(dto.getImageUrl()); 
        if(dto.getIsAvailable() != null) p.setIsAvailable(dto.getIsAvailable());
        if(dto.getSku() != null) {
            if(!dto.getSku().equals(p.getSku()) && repo.existsBySku(dto.getSku())) {
                throw new DuplicateResourceException("Product", "sku", dto.getSku());
            }
            p.setSku(dto.getSku());
        }
        return mapToDTO(repo.save(p));
    }

    @Override 
    public void updateStock(Long id, Integer q) {
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
        int ns = p.getStockQuantity() + q;
        if(ns < 0) throw new IllegalArgumentException("Stock negative nahi ho sakta");
        p.setStockQuantity(ns); 
        repo.save(p);
    }

    @Override 
    public List<ProductResponseDTO> getLowStockProducts(Integer t) { 
        return repo.findLowStockProducts(t).stream().map(this::mapToDTO).collect(Collectors.toList()); 
    }

    @Override 
    public boolean existsBySku(String s) { 
        return repo.existsBySku(s); 
    }
}