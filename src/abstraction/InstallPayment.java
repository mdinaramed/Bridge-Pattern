package abstraction;
import gateway.PaymentGateway;

public class InstallPayment extends Payment {
    private int months;

    public InstallPayment(double amount, String currency, int months, PaymentGateway paymentgateway){
        super(amount, currency, paymentgateway);
        this.months = months;
    }
    @Override
    public void pay(){
        double monthly =amount/months;
        System.out.println("Installment plan:" +months+"months");
        gateway.processPayment(monthly,currency);
    }
}
