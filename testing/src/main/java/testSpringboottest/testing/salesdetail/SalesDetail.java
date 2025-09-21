package testSpringboottest.testing.salesdetail;

import jakarta.persistence.*;
import lombok.*;
import testSpringboottest.testing.Item.Item;
import testSpringboottest.testing.Sales.Sales;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "transaction") // hati2 reserved word di sebagian DB
public class SalesDetail {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaction")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sales")
    private Sales sales;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_item")
    private Item item;

    private Integer quantity;
    private Double price;
    private Double amount; // price * quantity
}
