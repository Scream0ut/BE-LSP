package testSpringboottest.testing.Sales;

import jakarta.persistence.*;
import lombok.*;
import testSpringboottest.testing.customer.Customer;
import testSpringboottest.testing.salesdetail.SalesDetail;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "sales")
public class Sales {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sales")
    private Long id;

    @Column(name = "tgl_sales")
    private LocalDate salesDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_customer")
    private Customer customer;

    @Column(name = "do_number")
    private String deliveryOrderNumber;

    private String status;

    @OneToMany(mappedBy = "sales", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SalesDetail> details = new ArrayList<>();
}
