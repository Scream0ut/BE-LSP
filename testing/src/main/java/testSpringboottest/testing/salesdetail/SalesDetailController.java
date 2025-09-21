package testSpringboottest.testing.salesdetail;

import testSpringboottest.testing.salesdetail.*;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/sales-details")
public class SalesDetailController {
    private final SalesDetailRepository repo;
    public SalesDetailController(SalesDetailRepository repo){ this.repo = repo; }

    @GetMapping public List<SalesDetail> all(){ return repo.findAll(); }
    @GetMapping("/{id}") public SalesDetail one(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
