
package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.exception.ProductNotFound;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo){
        this.repo=repo;
    }

    public List<Product> getAllProducts() {
        return repo.getAllProducts();
    }

    public Product addProduct(Product product) {
      return repo.addProduct(product);
    }

    public Product getProductById(Long id) {
       return repo.getProductById(id).orElseThrow(()->new ProductNotFound(id));
    }

    public void deleteProduct(Long id) {
        repo.deleteProduct(id);
    }

    public List<Product> findByName(String name) {
        return repo.findByName(name);
    }
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();

        for (Product p : repo.getAllProducts()) {
            summaries.add(p.getSummary());
        }

        return summaries;
    }



}