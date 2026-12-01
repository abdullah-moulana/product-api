# Testing Notes — Tutorial 8

**(a) What I tested and why:** `DigitalProductTest` checks the price rule (no negative prices) and the discount rule at both boundaries (0, 0.20) and just outside them (-0.01, 0.21); `ProductServiceTest` has a success and a failure test for finding and deleting products, plus `verify` checks that `save` and `delete` really reach the repository; `InMemoryProductRepositoryTest` checks id assignment, empty lookups and deletion; and `ProductControllerTest` uses `@WebMvcTest` to prove `GET /products/99` returns 404. The boundary tests found a real bug: `applyDiscount(0.21)` and `setPrice(-0.01)` were accepted until I added the checks.

**(b) Why the repository is mocked:** In `ProductServiceTest` the `ProductRepository` is a Mockito `@Mock`, so the service is tested on its own — if a test fails, the bug is in a business rule in `ProductService`, not in storage.

**(c) Coverage:** The IntelliJ coverage report shows `ProductService` at XX% line coverage; `InMemoryProductRepository` went from mostly red to covered once its own test class was added, and the parts still not tested are `CustomerController` and `HelloController`, which contain no business rules.