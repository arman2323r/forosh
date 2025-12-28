package foroosh.model.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder


public class Product {
    private Long id;
    private String name;
    private String brand;
    private String serialNumber;
    private String description;
    private Double price;
    private int quantity;


    public Product(String name, String brand, String serialNumber, String description) {
        this.name = name;
        this.brand = brand;
        this.serialNumber = serialNumber;
        this.description = description;
        this.price = price;
        this.quantity = quantity;

    }
}
