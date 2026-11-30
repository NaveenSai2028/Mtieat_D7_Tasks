package payment;

public class CardPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Card Payment of Rs. " + String.format("%.2f", amount) + " -> POS terminal approved.");
    }

    @Override
    public String getPaymentMode() {
        return "Card";
    }
}