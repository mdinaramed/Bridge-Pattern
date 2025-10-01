package abstraction;
import gateway.PaymentGateway;

public class SubscriptionPayment extends Payment{
    public SubscriptionPayment(double amount, String currency, PaymentGateway gateway){
        super(amount, currency, gateway);
    }
    @Override
    public void pay(){
        System.out.println("Recurring subscription payment");
        gateway.processPayment(amount, currency);
    }
}
