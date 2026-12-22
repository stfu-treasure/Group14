package com.studentmarketplace.group14;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    // GET all products
    @GetMapping("/Product")
    public List<Product> viewProduct() {
        return service.viewProduct();
    }

    // GET product by ID
    @GetMapping("/Product/{id}")
    public Optional<Product> findProduct(@PathVariable int id) {
        return service.findProduct(id);
    }

    // POST: Add product
    @PostMapping("/Product")
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    // PUT: Update product
    @PutMapping("/Product/{id}")
    public Product updateProduct(@PathVariable int id,
                                 @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // DELETE: Delete product
    @DeleteMapping("/Product/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }
}
