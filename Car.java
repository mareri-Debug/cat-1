// Subclass inheriting from Vehicle
public class Car extends Vehicle {
    private String fuelType;

    // Constructor
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);  // Call parent constructor
        this.fuelType = fuelType;
    }

    // Overriding displayDetails method
    @Override
    public void displayDetails() {
        super.displayDetails();  // Call Vehicle's method
        System.out.println("Fuel Type: " + fuelType);
    }
}
