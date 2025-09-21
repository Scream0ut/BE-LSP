package testSpringboottest.testing.dto;

import java.time.LocalDate;
import java.util.List;

public class dtoAll {
    public record SalesDTO(
            Long id, String status, String salesDate,
            String customerName,
            List<DetailDTO> details
    ) {}

    public record DetailDTO(
            String itemName, Integer quantity, Double price, Double amount
    ) {}


    public record SalesSummaryDTO(
            Long id,
            LocalDate salesDate,
            String deliveryOrderNumber,
            String status,
            Long customerId,
            String customerName
    ) {}
}
