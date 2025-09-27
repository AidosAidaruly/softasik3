
public class ShopApp {
    private final PaymentProcessor paymentProcessor;

    public ShopApp(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void checkout(double total) {
        System.out.println("ShopApp: Starting checkout for $" + total);
        paymentProcessor.processPayment(total);
        System.out.println("ShopApp: Payment completed.");
    }
}


