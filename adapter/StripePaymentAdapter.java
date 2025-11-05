package m8.hm.adapter;

public class StripePaymentAdapter implements IPaymentProcessor {
    private final StripePaymentService stripe;

    public StripePaymentAdapter(StripePaymentService stripe) {
        this.stripe = stripe;
    }

    @Override
    public boolean ProcessPayment(double amount) {
        String tx = stripe.MakeTransaction(amount);
        boolean ok = tx != null && !tx.isEmpty();
        System.out.printf("StripeAdapter: adapted transaction %s -> success=%s%n", tx, ok);
        return ok;
    }
}