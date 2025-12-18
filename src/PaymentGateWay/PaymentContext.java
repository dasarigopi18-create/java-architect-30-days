package PaymentGateWay;

public class PaymentContext {
    private Payment paymentMethod;

    public void setPaymentMethod(Payment payment) {
        this.paymentMethod = payment;
    }

    public boolean pay(double amount, String details) {
        if(paymentMethod == null) {
            System.out.println("No Payment Method Selected");
            return false;
        }
        boolean success = paymentMethod.processPayment(amount, details);
        if(success) {
            System.out.println("Payment Done Via " + paymentMethod.getPaymentType());
        }
        return success;
    }

}
