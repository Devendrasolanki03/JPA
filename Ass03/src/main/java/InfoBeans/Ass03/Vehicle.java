package InfoBeans.Ass03;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Integer id;

    private String brand;
    private String model;
    private String type;  // Car, Bike, Truck
    private Double price;

    // Constructors
    public Vehicle() {}

    public Vehicle(String brand, String model, String type, Double price) {
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.price = price;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    @Override
    public String toString() {
        return "Vehicle [ID=" + id + ", Brand=" + brand + ", Model=" + model +
                ", Type=" + type + ", Price=" + price + "]";
    }
}