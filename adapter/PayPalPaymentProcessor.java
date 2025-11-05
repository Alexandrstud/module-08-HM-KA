package m8.hm.adapter;

public class PayPalPaymentProcessor implements IPaymentProcessor {
    private final String merchantId;

    public PayPalPaymentProcessor(String merchantId) {
        this.merchantId = merchantId;
    }

    @Override
    public boolean ProcessPayment(double amount) {
        System.out.printf("PayPal: processing payment %.2f for merchant %s%n", amount, merchantId);
        return true;
    }
}