package testSpringboottest.testing.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import testSpringboottest.testing.level.Level;
import testSpringboottest.testing.level.LevelRepository;
import testSpringboottest.testing.petugas.Petugas;
import testSpringboottest.testing.petugas.PetugasRepository;


@Configuration
public class SeedConfig {

    @Bean
    CommandLineRunner seedLevelsAndUsers(LevelRepository levelRepo, PetugasRepository userRepo) {
        return args -> {
            // --- Seed LEVELS ---
            Level adminLv   = levelRepo.findByLevel("ADMIN").orElseGet(() -> levelRepo.save(new Level(null, "ADMIN")));
            Level managerLv = levelRepo.findByLevel("MANAGER").orElseGet(() -> levelRepo.save(new Level(null, "MANAGER")));
            Level kasirLv   = levelRepo.findByLevel("KASIR").orElseGet(() -> levelRepo.save(new Level(null, "KASIR")));

            // --- Seed USERS (skip kalau username sudah ada) ---
            if (userRepo.findByUsername("admin").isEmpty()) {
                Petugas u = new Petugas();
                u.setName("Administrator");
                u.setUsername("admin");
                u.setPassword("admin");     // PLAIN TEXT (untuk demo)
                u.setLevel(adminLv);
                userRepo.save(u);
            }

            if (userRepo.findByUsername("manager").isEmpty()) {
                Petugas u = new Petugas();
                u.setName("Manajer Toko");
                u.setUsername("manager");
                u.setPassword("1234");
                u.setLevel(managerLv);
                userRepo.save(u);
            }

            if (userRepo.findByUsername("kasir").isEmpty()) {
                Petugas u = new Petugas();
                u.setName("Kasir 1");
                u.setUsername("kasir");
                u.setPassword("1234");
                u.setLevel(kasirLv);
                userRepo.save(u);
            }
        };
    }
}
