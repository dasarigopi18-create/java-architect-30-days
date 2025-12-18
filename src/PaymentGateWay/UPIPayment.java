package PaymentGateWay;

public class UPIPayment implements Payment{
    public String getUpiId() {
        return upiId;
    }

    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean processPayment(double amount, String details) {
        System.out.println("Processing " + amount + " via UPI " + upiId);
        return upiId.contains("@");
    }

    @Override
    public String getPaymentType() {
        return upiId;
    }
}
