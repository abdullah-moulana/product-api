package uk.ac.westminster.product_api.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.product_api.DigitalProduct;
import uk.ac.westminster.product_api.Product;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();   // fresh for every test
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        Product saved = repository.save(notes);

        assertNotNull(saved.getId());
        assertSame(notes, repository.findById(saved.getId()).get());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        assertTrue(repository.findById(999L).isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product notes = repository.save(
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1));
        Long id = notes.getId();

        repository.delete(id);

        assertTrue(repository.findById(id).isEmpty());
    }

    @Test
    void shouldReturnSeedProductsFromFindAll() {
        assertEquals(2, repository.findAll().size());
    }
}