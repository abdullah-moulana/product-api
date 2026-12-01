package uk.ac.westminster.product_api;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    // Constructor injection — one constructor, so Spring uses it automatically.
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Tutorial 5: every product answers in its own way — no type checks here
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    // Returns 404 JSON (via GlobalExceptionHandler) if the id does not exist
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Tutorial 5: Product is abstract, so Jackson cannot build one from JSON.
    // Temporary fix — accept a concrete subclass.
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    // POST a DigitalProduct (keeps downloadUrl and fileSizeMB)
    @PostMapping("/products/digital")
    public Product addDigitalProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    // POST a PhysicalProduct (keeps weightKg and dimensions)
    @PostMapping("/products/physical")
    public Product addPhysicalProduct(@RequestBody PhysicalProduct product) {
        return productService.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}