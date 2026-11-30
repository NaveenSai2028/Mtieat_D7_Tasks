package payment;

public class UpiPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing UPI Payment of Rs. " + String.format("%.2f", amount) + " -> UPI QR scanned & instant confirmation received.");
    }

    @Override
    public String getPaymentMode() {
        return "UPI";
    }
}