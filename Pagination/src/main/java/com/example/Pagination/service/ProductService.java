package com.example.Pagination.service;

import com.example.Pagination.entity.Product;
import com.example.Pagination.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;


    // load 200 products in DB
    @PostConstruct
    public void initDB() {

        List<Product> products = IntStream.rangeClosed(1, 200)
                .mapToObj(i -> new Product(
                        "product" + i,
                        new Random().nextInt(100),
                        new Random().nextInt(50000)
                ))
                .collect(Collectors.toList());

        repository.saveAll(products);
    }

    // delete logic inside a method
    public void deleteProductById(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            System.out.println("Product with ID " + id + " deleted successfully!");
        } else {
            System.out.println("Product not found for ID: " + id);
        }
    }

    // Add Product
    public void addProduct(Product product) {
        product.setId(null);
        repository.save(product);
    }

    // Load all products
    public List<Product> findAllProducts() {
        return repository.findAll();
    }

    // Sorting
    public List<Product> findProductsWithSorting(String field) {
        return repository.findAll(Sort.by(Sort.Direction.ASC, field));
    }

    // Pagination
    public Page<Product> findProductsWithPagination(int offset, int pageSize) {
        return repository.findAll(PageRequest.of(offset, pageSize));
    }

    // Pagination + Sorting
    public Page<Product> findProductsWithPaginationAndSorting(int offset, int pageSize, String field) {
        return repository.findAll(
                PageRequest.of(offset, pageSize)
                        .withSort(Sort.by(field))
        );
    }

    // Another delete method (optional)
    public void deleteProduct(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Product not found: " + id);
        }
    }

    // Search products by name
    public List<Product> searchProductsByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    // UPDATE products Details
    public List<Product> filterProducts(String name,
                                        Double minPrice,
                                        Double maxPrice,
                                        Integer minQty,
                                        Integer maxQty) {

        // Default values if user doesn't pass anything
        double minP = (minPrice == null) ? 0 : minPrice;
        double maxP = (maxPrice == null) ? Double.MAX_VALUE : maxPrice;

        int minQ = (minQty == null) ? 0 : minQty;
        int maxQ = (maxQty == null) ? Integer.MAX_VALUE : maxQty;

        return repository.filterProducts(
                (name == null || name.isEmpty()) ? null : name,
                minP,
                maxP,
                minQ,
                maxQ
        );
    }

//    UPDATE PRODUCT DETAILS CODE START
    public Product updateProduct(Integer id, Product newData) {

        Product existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));

        if (newData.getName() != null) {
            existing.setName(newData.getName());
        }

        if (newData.getQuantity() != null) {
            existing.setQuantity(newData.getQuantity());
        }

        if (newData.getPrice() != null) {
            existing.setPrice(newData.getPrice());
        }

        return repository.save(existing);
    }
//    UPDATE PRODUCT DETAILS CODE END


}
