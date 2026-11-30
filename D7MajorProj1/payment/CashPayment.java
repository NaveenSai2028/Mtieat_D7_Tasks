package payment;

public class CashPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Cash Payment of Rs. " + String.format("%.2f", amount) + " -> Cash received & verified.");
    }

    @Override
    public String getPaymentMode() {
        return "Cash";
    }
}