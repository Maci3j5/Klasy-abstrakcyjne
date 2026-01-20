public class GasCar extends Car {

    public GasCar(String brand, double costPerKm) {
        super(brand, costPerKm);
    }

    @Override
    public String type() {
        return "gas_car";
    }
}
