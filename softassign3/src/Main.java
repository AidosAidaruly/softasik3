public class Main {
    public static void main(String[] args) {
        JavaScriptPaymentService jsService = new JavaScriptPaymentService();

        PaymentProcessor adapter = new JavaScriptPaymentAdapter(jsService);

        ShopApp shop = new ShopApp(adapter);

        shop.checkout(49.99);
    }
}