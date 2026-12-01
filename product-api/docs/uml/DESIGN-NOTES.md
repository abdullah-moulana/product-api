

**(a) Modularity:** I applied the Dependency Inversion principle — `ProductService.java` depends only on the `ProductRepository` interface (`repository/ProductRepository.java`), so the service holds the business rules and the storage lives separately in `repository/InMemoryProductRepository.java`.

**(b) Testability:** Because `ProductController` and `ProductService` now receive their dependencies through their constructors (no `@Autowired` fields), I can create them in a plain test with `new ProductService(fakeRepository)` and pass in a fake or mock repository, which was impossible in Lecture 6 when the service built its own `List<Product>`.

**(c) Swap test:** If I moved to a database, I would only add a new class such as `JdbcProductRepository implements ProductRepository` and remove `InMemoryProductRepository` — zero lines of `ProductService.java` or `ProductController.java` would change, because they only know the interface.