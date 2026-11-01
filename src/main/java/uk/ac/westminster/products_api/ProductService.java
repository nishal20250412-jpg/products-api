
package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private List<Product> Products = new ArrayList<>();
    private long nextID = 1L;

    public List<Product> getAllProducts() {
        return Products;
    }

    public Product addProduct(Product product) {
        product.setId(nextID);
        nextID++;
        Products.add(product);
        return product;
    }

    public Optional<Product> getProductById(Long id) {
        return Products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public void deleteProduct(Long id) {
        Products.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> findByName(String name) {
        return Products.stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    public ProductService() {
        addProduct(new DigitalProduct(
                null,
                "Java Course",
                2500.0,
                "https://example.com/java",
                500.0
        ));

        addProduct(new PhysicalProduct(
                null,
                "Laptop",
                150000.0,
                2.5,
                "35 x 25 x 2 cm"
        ));
    }
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : Products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}