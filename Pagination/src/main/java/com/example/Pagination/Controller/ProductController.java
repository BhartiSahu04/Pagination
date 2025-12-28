package com.example.Pagination.Controller;

import com.example.Pagination.entity.Product;
import com.example.Pagination.service.ProductService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/products")
@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/create")
    public APIResponse<@NonNull String> createProduct(@RequestBody Product product) {
        service.addProduct(product);
        return new APIResponse<>(1, "Product Created");
    }

    @GetMapping("/get")
//	Get All The Project present in my DB
    private APIResponse<List<Product>> getProducts() {
        List<Product> products = service.findAllProducts();
        return new APIResponse<>(products.size(), products);
    }

    @GetMapping("/{field}")
//	Get All The  sorted Products  Based on any field present in my DB
    private APIResponse<List<Product>> getProductsWithSort(@PathVariable String field) {
        List<Product> products = service.findProductsWithSorting(field);
        return new APIResponse<>(products.size(), products);
    }

    @GetMapping("/pagination/{offset}/{pageSize}")
//	Get All The  sorted Products  Based on any field present in my DB
    private APIResponse<Page<Product>> getProductsWithPagination(@PathVariable int offset, @PathVariable int pageSize) {
        Page<Product> productsWithPagination = service.findProductsWithPagination(offset, pageSize);
        return new APIResponse<>(productsWithPagination.getSize(), productsWithPagination);
    }

    @GetMapping("/paginationAndSort/{offset}/{pageSize}/{field}")
//	Get All The  sorted Products  Based on any field present in my DB
    private APIResponse<Page<Product>> getProductsWithPaginationAndSort(@PathVariable int offset, @PathVariable int pageSize, @PathVariable String field) {
        Page<Product> productsWithPagination = service.findProductsWithPaginationAndSorting(offset, pageSize, field);
        return new APIResponse<>(productsWithPagination.getSize(), productsWithPagination);
    }


    @DeleteMapping("/productsby/{id}")
//    Delete Product using id
    public ResponseEntity<String> deleteProduct(@PathVariable Integer id) {
        service.deleteProduct(id);
        return ResponseEntity.ok("Deleted product ID = " + id);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String name) {
        return service.searchProductsByName(name);
    }

    @GetMapping("/filter")
    public APIResponse<List<Product>> filterProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minQty,
            @RequestParam(required = false) Integer maxQty
    ) {
        List<Product> products = service.filterProducts(name, minPrice, maxPrice, minQty, maxQty);
        return new APIResponse<>(products.size(), products);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, @RequestBody Product product) {
        Product updated = service.updateProduct(id, product);
        if (updated == null) {
            return ResponseEntity.badRequest().body("Product Not Found for ID: " + id);
        }
        return ResponseEntity.ok(updated);
    }



}
