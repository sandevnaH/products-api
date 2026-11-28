# Tutorial 7 – Design Notes

1. Modularity: I applied the Dependency Inversion Principle – ProductService depends only on the ProductRepository interface (repository/ProductRepository.java), not on InMemoryProductRepository.
2. Testability: because ProductService and ProductController now receive their dependencies through constructors, a test can create them with `new ProductService(fakeRepository)`, which was impossible with @Autowired field injection before.
3. Swap test: moving to a database would only require a new class implementing ProductRepository (e.g. JdbcProductRepository); ProductService and ProductController would not change at all.