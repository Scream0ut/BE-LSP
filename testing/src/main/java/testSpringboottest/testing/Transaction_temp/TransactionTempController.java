package testSpringboottest.testing.Transaction_temp;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/cart")
public class TransactionTempController {
    private final TransactionTempRepository repo;
    public TransactionTempController(TransactionTempRepository repo){ this.repo = repo; }

    @GetMapping public List<TransactionTemp> all(){ return repo.findAll(); }
    @PostMapping public TransactionTemp add(@RequestBody TransactionTemp t){ return repo.save(t); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
    @DeleteMapping("/session/{sessionId}") public void clear(@PathVariable String sessionId){ repo.deleteBySessionId(sessionId); }
}
