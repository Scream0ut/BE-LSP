package testSpringboottest.testing.level;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/levels")
@CrossOrigin(origins = "http://localhost:5173")
public class LevelController {
    private final LevelRepository repo;
    public LevelController(LevelRepository repo){ this.repo = repo; }

    @GetMapping public List<Level> all(){ return repo.findAll(); }
    @GetMapping("/{id}") public Level one(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }
    @PostMapping public Level create(@RequestBody Level l){ return repo.save(l); }
    @PutMapping("/{id}") public Level update(@PathVariable Long id, @RequestBody Level l){ l.setId(id); return repo.save(l); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
