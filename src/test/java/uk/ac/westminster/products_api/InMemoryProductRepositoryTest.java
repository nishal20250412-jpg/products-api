package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.InMemoryProductRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// No Mockito here: the repository has no collaborators, so we create it with new.
class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository(); // fresh for every test
    }

    @Test
    void shouldAssignIdWhenAddingNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        Product saved = repository.addProduct(notes);

        // The constructor adds seed products, so we never assume the id is 1.
        assertNotNull(saved.getId());
        assertSame(notes, repository.getProductById(saved.getId()).get());
    }

    @Test
    void shouldGiveEachNewProductADifferentId() {
        Product first = repository.addProduct(
                new DigitalProduct(null, "Notes A", 1.00, "/dl/a", 1.0));
        Product second = repository.addProduct(
                new DigitalProduct(null, "Notes B", 2.00, "/dl/b", 1.0));

        assertNotEquals(first.getId(), second.getId());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        assertTrue(repository.getProductById(999L).isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product saved = repository.addProduct(
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1));

        repository.deleteProduct(saved.getId());

        assertTrue(repository.getProductById(saved.getId()).isEmpty());
    }

    @Test
    void shouldContainSeedProductsWhenCreated() {
        List<Product> all = repository.getAllProducts();

        assertEquals(2, all.size());
    }

    @Test
    void shouldFindProductsByName() {
        List<Product> result = repository.findByName("Laptop");

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
    }
}
