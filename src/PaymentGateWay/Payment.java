package PaymentGateWay;

public interface Payment {
    boolean processPayment(double amount, String details);
    String getPaymentType();
}
