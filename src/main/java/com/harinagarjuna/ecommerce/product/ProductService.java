package com.harinagarjuna.ecommerce.product;

import com.harinagarjuna.ecommerce.product.dtos.ProductRequestDTO;
import com.harinagarjuna.ecommerce.product.dtos.ProductResponseDTO;
import java.util.List;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);


    ProductResponseDTO getProductById(Long id);

    List<ProductResponseDTO> getAllProducts(Long categoryId);

    List<ProductResponseDTO> getAllProducts();

    List<ProductResponseDTO> getProductsByCategoryId(Long categoryId);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO);

    void deleteProduct(Long id);

    void reduceStock(Long productId, int quantity);

    void increaseStock(Long productId, int quantity);
}