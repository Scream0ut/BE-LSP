package testSpringboottest.testing.level;

import jakarta.persistence.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "level")
public class Level {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_level")
    private Long id;

    private String level;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
