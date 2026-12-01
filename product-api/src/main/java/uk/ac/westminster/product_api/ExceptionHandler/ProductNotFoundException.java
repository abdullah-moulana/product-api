package uk.ac.westminster.product_api.ExceptionHandler;

// Thrown by the service when a product id does not exist -> 404
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product with id " + id + " not found");
    }
}