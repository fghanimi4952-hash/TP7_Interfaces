package tp7.paiement;

public class MainPaiement {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        processor.addMethod(new CreditCard("1234-5678-9012-3456", "Alice Dupont", 500));
        processor.addMethod(new PayPal("bob@example.com", 200));
        processor.addMethod(new Bitcoin("1A2b3C4d5E", 0.1));

        processor.processPayments(100);
    }
}
