package testSpringboottest.testing.customer;

import jakarta.persistence.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "customer")
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_customer")
    private Long id;

    @Column(name = "nama_customer")
    private String name;

    private String alamat;
    private String telp;
    private String fax;
    private String email;
}
