package gateway;

public class KaspiGateway implements PaymentGateway {

    @Override
    public void processPayment(double amount, String currency) {
        System.out.println("Paid " + amount + " " + currency+ " via Kaspi");
    }
}
