package testSpringboottest.testing.Item;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "http://localhost:5173")
public class ItemController {
    private final ItemRepository repo;
    public ItemController(ItemRepository repo){ this.repo = repo; }

    @GetMapping public List<Item> all(){ return repo.findAll(); }
    @GetMapping("/{id}") public Item one(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }
    @PostMapping public Item create(@RequestBody Item it){ return repo.save(it); }
    @PutMapping("/{id}") public Item update(@PathVariable Long id, @RequestBody Item it){ it.setId(id); return repo.save(it); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}