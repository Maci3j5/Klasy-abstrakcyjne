public class ElectricCar extends Car {

    public ElectricCar(String brand, double costPerKm) {
        super(brand, costPerKm);
    }

    @Override
    public String type() {
        return "electric_car";
    }
}
