import abstraction.*;
import gateway.*;
public class Main {
    public static void main(String[] args) {
        Payment p1 = new InstallPayment(30000,"KZT",3, new MasterCardGateway());
        p1.pay();

        Payment p2 = new OneTimePayment(10000, "KZT", new KaspiGateway());
        p2.pay();

        Payment p3 = new SubscriptionPayment(15,"USD", new PayPalGateway());
        p3.pay();

        Payment p4 = new OneTimePayment(200, "USD", new VisaGateway());
        p4.pay();

    }
}