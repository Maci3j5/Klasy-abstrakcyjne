public class SpeedingTicket extends  Ticket {

    public SpeedingTicket(String driverName, int amount) {
        super(driverName, amount);
    }

    @Override
    public String reason(){
        return "Speeding";
    }
}
