package com.tutorial.apidemo.Spring.Boot.Tutorial.controllers;

import com.tutorial.apidemo.Spring.Boot.Tutorial.models.Product;
import com.tutorial.apidemo.Spring.Boot.Tutorial.models.ResponseObject;
import com.tutorial.apidemo.Spring.Boot.Tutorial.repositoris.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/v1/Products")
public class ProductController {
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @Autowired // đối tượng ProductRepository sẽ được tạo ra ngay khi app được tạo (Singleton Pattern)
    private ProductRepository repository;

    @GetMapping("")
    List<Product> getAllProducts() {
//        return List.of(
//                new Product(1L, "Macbook pro 16 inch", 2020, 2400.0, ""),
//                new Product(2L, "Iphone Air", 2026, 945.2, "")
//        );
        return repository.findAll();
    }

    @GetMapping("/{id}")
    ResponseEntity<ResponseObject> findById(@PathVariable Long id) {
        Optional<Product> foundProduct = repository.findById(id);
        if (foundProduct.isPresent()) { // Kiểm tra foundProduct có tồn tại không, có khác null không
            return ResponseEntity.status(HttpStatus.OK).body(
                    new ResponseObject("OK", "Query product successfully", foundProduct)
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ResponseObject("Failed", "Cannot find product with id: " + id, "")
            );
        }
    }

    // POST
    @PostMapping("/insert")
    ResponseEntity<ResponseObject> insertProduct(@RequestBody Product newProduct) {
        List<Product> foundProduct = repository.findByProductName(newProduct.getProductName().trim());
        logger.info("Found Product: " + foundProduct);
        if (!foundProduct.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(new ResponseObject("Failed", "Product name already taken", ""));
        }
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseObject("OK", "Insert Product successfully", repository.save(newProduct))
        );
    }

    //upsert (update if found, otherwise insert
    @PutMapping("/{id}")
    ResponseEntity<ResponseObject> updateProduct(@RequestBody Product newProduct, @PathVariable Long id) {
        Product updateProduct = repository.findById(id).map(product -> {
            product.setProductName(newProduct.getProductName());
            product.setPrice(newProduct.getPrice());
            product.setPrice(newProduct.getPrice());
            product.setUrl(newProduct.getUrl());
            product.setYear(newProduct.getYear());
            return repository.save(product);
        }).orElseGet(() -> {
            return repository.save(newProduct);
        });
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("OK", "Update Product successfully", updateProduct));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<ResponseObject> deleteProduct(@PathVariable Long id) {
        boolean existProduct = repository.existsById(id);
        if (existProduct) {
            repository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseObject("OK", "Delete Product successfully", ""));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseObject("Failed", "Cannot find product to delete or product had been deleted", ""));
        }
    }

}