package edu.catalog;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/external/products")
public class PartnerProductController {
    private final PartnerProductRepository products;
    public PartnerProductController(PartnerProductRepository products) { this.products = products; }

    @GetMapping public List<PartnerProduct> list() { return products.findAll(); }
    @GetMapping("/{id}") public PartnerProduct get(@PathVariable Long id) { return find(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PartnerProduct create(@RequestBody PartnerProduct product) { product.setId(null); return products.save(product); }
    @PutMapping("/{id}")
    public PartnerProduct update(@PathVariable Long id, @RequestBody PartnerProduct incoming) {
        PartnerProduct current = find(id);
        current.setName(incoming.getName()); current.setDescription(incoming.getDescription()); current.setPrice(incoming.getPrice());
        return products.save(current);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { products.delete(find(id)); }
    private PartnerProduct find(Long id) { return products.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Partner product not found")); }
}
