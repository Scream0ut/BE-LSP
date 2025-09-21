package testSpringboottest.testing.petugas;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class PetugasController {
    private final PetugasRepository repo;
    public PetugasController(PetugasRepository repo){ this.repo = repo; }

    @GetMapping public List<Petugas> all(){ return repo.findAll(); }
    @GetMapping("/{id}") public Petugas one(@PathVariable Long id){ return repo.findById(id).orElseThrow(); }
    @PostMapping public Petugas create(@RequestBody Petugas u){ return repo.save(u); }
    @PutMapping("/{id}") public Petugas update(@PathVariable Long id, @RequestBody Petugas u){ u.setId(id); return repo.save(u); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password){
        return repo.findByUsernameAndPassword(username, password)
                .map(user -> ResponseEntity.ok(
                        java.util.Map.of(
                                "id", user.getId(),
                                "nama", user.getName(),
                                "username", user.getUsername(),
                                "level", user.getLevel().getLevel(), // misalnya ADMIN/KASIR/MANAGER
                                "message", "Login berhasil"
                        )
                ))
                .orElse(ResponseEntity.status(401).body(
                        java.util.Map.of("message", "Username atau password salah")
                ));
    }

}
