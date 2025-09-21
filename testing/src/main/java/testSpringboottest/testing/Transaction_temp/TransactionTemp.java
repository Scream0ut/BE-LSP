package testSpringboottest.testing.Transaction_temp;

import jakarta.persistence.*;
import lombok.*;
import testSpringboottest.testing.Item.Item;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "transaction_temp") // mengikuti label di ERD (typo?), kalau mau ganti: "transaction_temp"
public class TransactionTemp {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaction")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "id_item")
    private Item item;

    private Integer quantity;
    private Double price;
    private Double amount;

    @Column(name = "session_id")
    private String sessionId;

    private String remark;
}