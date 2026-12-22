package com.studentmarketplace.group14;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    // GET all products
    public List<Product> viewProduct() {
        return repo.findAll();
    }

    // GET product by ID
    public Optional<Product> findProduct(int id) {
        return repo.findById(id);
    }

    // POST: Add a product
    public Product addProduct(Product product) {
        return repo.save(product);
    }

    // PUT: Update a product
    public Product updateProduct(int id, Product product) {
        Product existingProduct = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existingProduct.setNameOfProduct(product.getNameOfProduct());
        existingProduct.setProductName(product.getProductName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setProducer(product.getProducer());

        return repo.save(existingProduct);
    }

    // DELETE: Delete a product
    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
}
