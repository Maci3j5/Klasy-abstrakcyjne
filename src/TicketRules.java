public class TicketRules {

    public static boolean isHighFine(Ticket ticket) {
        if (ticket.amount >= 500) {
            return true;
        } else {
            return false;
        }
    }
}
