package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.model.Product;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    @Override
    public Product save(Product product) {
        // Assign an ID if the product has no ID
        if (product.getId() == null) {
            product.setId(nextId++);
        }

        // Store the product using its ID
        store.put(product.getId(), product);

        // Return the product
        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));

    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }


}
