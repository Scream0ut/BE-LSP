package testSpringboottest.testing.petugas;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PetugasRepository extends JpaRepository<Petugas, Long> {
    boolean existsByUsernameAndPassword(String username, String password);
    Optional<Petugas> findByUsernameAndPassword(String username, String password);
    Optional<Petugas> findByUsername(String username);
}
