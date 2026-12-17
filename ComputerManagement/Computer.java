import java.time.Year

public class Computer {
    private int id;
    private String manufacturer;
    private int yearOfManufacture;
    private double price;

    public Computer(int id, String manufacturer, int yearOfManufacture, double price) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.yearOfManufacture = yearOfManufacture;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public double getPrice() {
        return price;
    }
}