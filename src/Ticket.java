public abstract class Ticket {
    String driverName;
    int amount;

    public Ticket(String driverName, int amount) {
        this.driverName = driverName;
        this.amount = amount;
    }

    public abstract String reason();

    public String info() {
        return driverName + " | " + reason() + " | " + "fine=" + amount;
    }
}
