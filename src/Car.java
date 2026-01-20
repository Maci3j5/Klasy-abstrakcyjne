public abstract class Car {
    String brand;
    double costPerKm;

    public Car (String brand, double costPerKm) {
        this.brand = brand;
        this.costPerKm = costPerKm;
    }

    public abstract String type();

    public String description() {
        return "This is " + brand + ", it's a " + type() + " and 100km ride cost " + costPerKm + " zł.";
    }
}
