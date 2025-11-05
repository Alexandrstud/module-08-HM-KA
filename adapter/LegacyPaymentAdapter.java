package m8.hm.adapter;

public class LegacyPaymentAdapter implements IPaymentProcessor {
    private final LegacyPaymentService legacy;

    public LegacyPaymentAdapter(LegacyPaymentService legacy) {
        this.legacy = legacy;
    }

    @Override
    public boolean ProcessPayment(double amount) {
        int cents = (int) Math.round(amount * 100);
        boolean ok = legacy.makePaymentInCents(cents);
        System.out.printf("LegacyAdapter: converted %.2f -> %d cents -> success=%s%n", amount, cents, ok);
        return ok;
    }
}