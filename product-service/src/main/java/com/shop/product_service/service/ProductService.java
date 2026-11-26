package com.shop.product_service.service;

import com.shop.product_service.entity.Product;
import com.shop.product_service.repository.ProductRepository;
import jakarta.validation.Valid;
import org.hibernate.annotations.SecondaryRow;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public Product createProduct(Product product) {
        return productRepository.save(product);
    }


    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }


    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Product Not Found with id: "+id));
    }

    public Product updateProduct(Long id, Map<String, Object> update) {

        Product existingProduct = productRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Product Not Found with id: "+id));

        if (update.containsKey("name")) {
            existingProduct.setName((String) update.get("name"));
        }
        if (update.containsKey("description")) {
            existingProduct.setDescription((String) update.get("description"));
        }
        if (update.containsKey("price")) {
            Object price = update.get("price");
            if (price instanceof Number) {
                existingProduct.setPrice(new java.math.BigDecimal(price.toString()));
            }else {
                throw new IllegalArgumentException(
                        "Price must be a number");
            }
        }

        if (update.containsKey("stock")) {
            Object stock = update.get("stock");

            if (stock instanceof Number && ((Number) stock).doubleValue()
                    == ((Number) stock).intValue()) {

                existingProduct.setStock(((Number) stock).intValue());
            } else {
                throw new IllegalArgumentException(
                        "Stock must be an integer");
            }
        }


        return productRepository.save(existingProduct);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
