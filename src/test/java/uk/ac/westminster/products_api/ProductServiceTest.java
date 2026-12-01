package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.exception.ProductNotFound;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;
import uk.ac.westminster.products_api.service.ProductService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    // A fake repository: no storage code runs, so a failure here is a service problem.
    @Mock
    private ProductRepository repository;

    // The REAL service, built by Mockito through its constructor, holding the fake.
    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    // ---------- Activity 2: the paths through the service ----------

    @Test
    void shouldReturnAllProducts() {
        when(repository.getAllProducts()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnProductById() {
        when(repository.getProductById(1L)).thenReturn(Optional.of(ebook));

        Product result = service.getProductById(1L);

        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(repository.getProductById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFound.class,
                () -> service.getProductById(99L));
    }

    @Test
    void shouldReturnSummariesOfAllProducts() {
        when(repository.getAllProducts()).thenReturn(List.of(ebook, monitor));

        List<String> result = service.getAllSummaries();

        assertEquals(List.of(
                "Digital: E-book | Download: /dl/1",
                "Physical: Monitor | Weight: 5.4 kg"), result);
    }

    @Test
    void shouldReturnMatchingProductsWhenSearchingByName() {
        when(repository.findByName("E-")).thenReturn(List.of(ebook));

        List<Product> result = service.findByName("E-");

        assertEquals(1, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    // ---------- Activity 3: verify what the service did ----------

    @Test
    void shouldSaveNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        when(repository.addProduct(notes)).thenReturn(notes);

        Product result = service.addProduct(notes);

        verify(repository).addProduct(notes);
        assertEquals("Course notes", result.getName());
    }

    @Test
    void shouldDeleteProductWhenFound() {
        when(repository.getProductById(1L)).thenReturn(Optional.of(ebook));

        service.deleteProduct(1L);

        verify(repository).deleteProduct(1L);
    }

    @Test
    void shouldNotDeleteWhenProductMissing() {
        when(repository.getProductById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFound.class,
                () -> service.deleteProduct(99L));

        verify(repository, never()).deleteProduct(any());
    }
}
