package m8.hm.adapter;

import java.util.UUID;

public class StripePaymentService {
    private final String apiKey;

    public StripePaymentService(String apiKey) {
        this.apiKey = apiKey;
    }

    public String MakeTransaction(double totalAmount) {
        String tx = "stripe_tx_" + UUID.randomUUID().toString();
        System.out.printf("StripeService: MakeTransaction called for %.2f, apiKey=%s, tx=%s%n", totalAmount, apiKey, tx);
        return tx;
    }
}