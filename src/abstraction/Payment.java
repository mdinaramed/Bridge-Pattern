package abstraction;
import gateway.PaymentGateway;

public abstract class Payment {
    protected double amount;
    protected String currency;
    protected PaymentGateway gateway;

    public Payment(double amount, String currency, PaymentGateway gateway) {
        this.amount = amount;
        this.currency = currency;
        this.gateway = gateway;
    }
    public abstract void pay();
}
