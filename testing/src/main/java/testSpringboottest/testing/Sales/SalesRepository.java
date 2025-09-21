package testSpringboottest.testing.Sales;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface SalesRepository extends JpaRepository<Sales, Long> {
    @Query("""
    select s from Sales s
    join fetch s.customer c
    order by s.id desc
  """)
    List<Sales> findAllWithCustomer();

    // Detail 1 transaksi: header + customer + details + item
    @Query("""
    select distinct s from Sales s
    join fetch s.customer c
    left join fetch s.details d
    left join fetch d.item i
    where s.id = :id
  """)
    Optional<Sales> findOneWithAll(Long id);
}
