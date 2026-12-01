package uk.ac.westminster.product_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.product_api.ExceptionHandler.ProductNotFoundException;
import uk.ac.westminster.product_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    // The interface, never the implementation.
    private final ProductRepository repository;

    // Constructor injection — no @Autowired needed (only one constructor)
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        getProductById(id);          // throws 404 if it is not there
        repository.delete(id);
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    // Tutorial 5: one line, no instanceof, no casts — polymorphism does the work
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}