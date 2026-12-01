package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    public List<Product> getAllProducts();
    public Product addProduct(Product product);
    public Optional<Product> getProductById(Long id);
    public void deleteProduct(Long id);
    List<Product> findByName(String name);
}
