public class InvoiceUtils {

    public static int sumAll(Service[] services) {
        int total = 0;
        for (int i = 0; i <= services.length - 1; i++ ) {
            total = (total + services[i].totalCost());
        }
        return total;
    }
}
