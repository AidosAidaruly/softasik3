// Adapter
public class JavaScriptPaymentAdapter implements PaymentProcessor {
    private final JavaScriptPaymentService jsService;

    public JavaScriptPaymentAdapter(JavaScriptPaymentService jsService) {
        this.jsService = jsService;
    }

    @Override
    public void processPayment(double amount) {
        jsService.charge(amount);
    }
}
