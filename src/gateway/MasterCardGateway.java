package gateway;

public class MasterCardGateway implements PaymentGateway {

    @Override
    public void processPayment(double amount, String currency) {
        System.out.println("Paid " + amount + " " + currency+ " via MasterCard");
    }
}
