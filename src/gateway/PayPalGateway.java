package gateway;

public class PayPalGateway implements PaymentGateway {

    @Override
    public void processPayment(double amount, String currency) {
        System.out.println("Paid " + amount + " " + currency+ " via PayPal");
    }
}
