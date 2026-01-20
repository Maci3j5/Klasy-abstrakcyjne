public abstract class Service {
    String name;
    int laborPrice;

    public  Service(String name, int laborPrice) {
        this.name = name;
        this.laborPrice = laborPrice;
    }

    public abstract int partsCost();

    public int totalCost() {
        return laborPrice + partsCost();
    }

    public String description() {
        return name + " | labor = " + laborPrice + " | parts = " + partsCost() + " | total = " + (laborPrice + partsCost());
    }
}
