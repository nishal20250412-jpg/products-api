package uk.ac.westminster.products_api.exception;

public class ProductNotFound extends RuntimeException {
    public ProductNotFound(long id) {
        super("Product not found"+id);
    }
}


