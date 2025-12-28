package foroosh.model.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@NoArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder

public class Order {
    private Long id;
    private Customer customer;
    private Product product;
    private int quantity;
    private LocalDate dateTime;

    public Order(Long id, Customer customer, Product product, int quantity, double price, LocalDate dateTime) {
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.dateTime = dateTime;
    }
}
