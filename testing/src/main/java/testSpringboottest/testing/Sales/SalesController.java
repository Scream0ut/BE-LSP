package testSpringboottest.testing.Sales;


import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import testSpringboottest.testing.Item.Item;
import testSpringboottest.testing.Item.ItemRepository;
import testSpringboottest.testing.customer.CustomerRepository;
import testSpringboottest.testing.dto.SalesCreateRequest;
import testSpringboottest.testing.dto.dtoAll;
import testSpringboottest.testing.petugas.Petugas;
import testSpringboottest.testing.salesdetail.SalesDetail;
import testSpringboottest.testing.salesdetail.SalesDetailRepository;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "http://localhost:5173")
public class SalesController {
    private final SalesRepository salesRepo;
    private final CustomerRepository customerRepo;
    private final ItemRepository itemRepo;
    private final SalesDetailRepository detailRepo;

    public SalesController(SalesRepository s, CustomerRepository c, ItemRepository i, SalesDetailRepository d){
        this.salesRepo = s; this.customerRepo = c; this.itemRepo = i; this.detailRepo = d;
    }


//    @GetMapping public List<Sales> all(){ return salesRepo.findAll(); }
//    @GetMapping("/{id}") public Sales one(@PathVariable Long id){ return salesRepo.findById(id).orElseThrow(); }


    @GetMapping
    public List<dtoAll.SalesSummaryDTO> all() {
        List<Sales> rows = salesRepo.findAllWithCustomer(); // customer sudah di-fetch
        return rows.stream()
                .map(s -> new dtoAll.SalesSummaryDTO(
                        s.getId(),
                        s.getSalesDate(),
                        s.getDeliveryOrderNumber(),
                        s.getStatus(),
                        s.getCustomer() != null ? s.getCustomer().getId() : null,
                        s.getCustomer() != null ? s.getCustomer().getName() : null
                ))
                .toList();
    }

    @GetMapping("/{id}")
    public dtoAll.SalesDTO one(@PathVariable Long id) {
        Sales s = salesRepo.findById(id).orElseThrow();
        var details = s.getDetails().stream()
                .map(d -> new dtoAll.DetailDTO(
                        d.getItem().getName(),
                        d.getQuantity(),
                        d.getPrice(),
                        d.getAmount() != null ? d.getAmount() : d.getQuantity() * d.getPrice()
                ))
                .toList();

        return new dtoAll.SalesDTO(
                s.getId(),
                s.getStatus(),
                s.getSalesDate().toString(),
                s.getCustomer().getName(),
                details
        );
    }

    @PostMapping
    @Transactional
    public Sales create(@RequestBody testSpringboottest.testing.dto.SalesCreateRequest req){
        var customer = customerRepo.findById(req.getCustomerId()).orElseThrow();
        Sales header = new Sales(null, req.getSalesDate(), customer, req.getDeliveryOrderNumber(), req.getStatus(), new java.util.ArrayList<>());
        Sales saved = salesRepo.save(header);

        for (var line : req.getLines()){
            Item item = itemRepo.findById(line.getItemId()).orElseThrow();
            SalesDetail d = new SalesDetail();
            d.setSales(saved);
            d.setItem(item);
            d.setQuantity(line.getQuantity());
            d.setPrice(line.getPrice());
            d.setAmount(line.getPrice() * line.getQuantity());
            detailRepo.save(d);
            saved.getDetails().add(d);
        }
        return saved;
    }
}
