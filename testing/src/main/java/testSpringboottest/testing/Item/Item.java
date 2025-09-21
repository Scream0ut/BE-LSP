package testSpringboottest.testing.Item;
import jakarta.persistence.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "item")
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item")
    private Long id;

    @Column(name = "nama_item")
    private String name;

    private String uom;           // satuan
    @Column(name = "harga_beli") private Double purchasePrice;
    @Column(name = "harga_jual") private Double sellPrice;
}
