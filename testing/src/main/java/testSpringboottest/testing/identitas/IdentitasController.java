package testSpringboottest.testing.identitas;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/identitas")
@CrossOrigin(origins = "http://localhost:5173")
public class IdentitasController {
    private final IdentitasRepository repo;
    public IdentitasController(IdentitasRepository repo){ this.repo = repo; }

    @GetMapping public List<Identitas> all(){ return repo.findAll(); }
    @GetMapping("/{id}") public Identitas one(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }
    @PostMapping public Identitas create(@RequestBody Identitas i){ return repo.save(i); }
    @PutMapping("/{id}") public Identitas update(@PathVariable Long id, @RequestBody Identitas i){ i.setId(id); return repo.save(i); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}