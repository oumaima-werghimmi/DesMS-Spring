package ma.enset.orderservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Getter
@Setter
public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;

    public String getName() {
        return this.name;
    }

    public String getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }
}
