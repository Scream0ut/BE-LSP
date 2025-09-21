package testSpringboottest.testing.identitas;

import jakarta.persistence.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "identitas")
public class Identitas {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_identitas")
    private Long id;

    @Column(name = "nama_identitas") private String namaIdentitas;
    @Column(name = "badan_hukum")    private String badanHukum;
    private String npwp;
    private String email;
    private String url;
    private String alamat;
    private String telp;
    private String fax;
    private String rekening;
    private String foto;
}
