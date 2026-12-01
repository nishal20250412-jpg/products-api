package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository

public class InMemoryProductRepository implements ProductRepository {

    private List<Product> Products = new ArrayList<>();
    private long nextID = 1L;

    public InMemoryProductRepository() {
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

    @Override
    public Product addProduct(Product product) {
        product.setId(nextID);
        nextID++;
        Products.add(product);
        return product;
    }
    @Override
    public List<Product> getAllProducts() {
        return Products;
    }
    @Override

    public Optional<Product> getProductById(Long id) {
        return Products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
    @Override
    public void deleteProduct(Long id) {
        Products.removeIf(p -> p.getId().equals(id));
    }

    @Override
    public List<Product> findByName(String name) {
        return Products.stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }



}
