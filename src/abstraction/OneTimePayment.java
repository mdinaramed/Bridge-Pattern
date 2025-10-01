package abstraction;
import gateway.PaymentGateway;

public class OneTimePayment extends Payment{
    public OneTimePayment(double amount,String currency, PaymentGateway gateway){
        super(amount, currency, gateway);
    }
    @Override
    public void pay(){
        gateway.processPayment(amount, currency);
    }
}
