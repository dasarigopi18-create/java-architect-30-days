package PaymentGateWay;

public class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    @Override
    public boolean processPayment(double amount, String details) {
        System.out.println("Processing Payment " + amount + " via Credit Card" + cardNumber.substring(cardNumber.length()-4));
        return cardNumber.startsWith("5");
    }

    @Override
    public String getPaymentType() {
        return "Credit Card";
    }
}
