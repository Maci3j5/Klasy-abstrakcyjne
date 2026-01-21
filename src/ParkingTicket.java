public class ParkingTicket extends Ticket{

    public ParkingTicket(String driverName, int amount) {
        super(driverName, amount);
    }

    @Override
    public String reason() {
        return "Bad parking";
    }
}
