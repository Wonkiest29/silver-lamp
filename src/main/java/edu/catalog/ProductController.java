package edu.catalog;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository products;
    public ProductController(ProductRepository products) { this.products = products; }

    @GetMapping public List<Product> list() { return products.findAll(); }
    @GetMapping("/{id}") public Product get(@PathVariable Long id) { return find(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody Product product) { product.setId(null); return products.save(product); }
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product incoming) {
        Product current = find(id); current.setName(incoming.getName()); current.setDescription(incoming.getDescription()); current.setPrice(incoming.getPrice()); return products.save(current);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { products.delete(find(id)); }
    private Product find(Long id) { return products.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found")); }
}
