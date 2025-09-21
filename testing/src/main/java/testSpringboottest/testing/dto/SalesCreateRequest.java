package testSpringboottest.testing.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class SalesCreateRequest {
    private LocalDate salesDate;
    private Long customerId;
    private String deliveryOrderNumber;
    private String status;
    private List<Line> lines;

    @Data public static class Line {
        private Long itemId;
        private Integer quantity;
        private Double price;
    }
}


