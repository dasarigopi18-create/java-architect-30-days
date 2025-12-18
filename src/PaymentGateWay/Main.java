package PaymentGateWay;

public class Main {
    public static void main(String[] args) {
        PaymentContext check = new PaymentContext();

        check.setPaymentMethod(new CreditCardPayment("42424242424242424242"));
        check.pay(500.00, "Credit Card");

        check.setPaymentMethod(new UPIPayment("gopidasari@hdfc.com"));
        check.pay(2000.00, "UPI");
    }
}
