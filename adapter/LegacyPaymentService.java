package m8.hm.adapter;

public class LegacyPaymentService {
    public boolean makePaymentInCents(int amountCents) {
        System.out.printf("LegacyService: makePaymentInCents called with %d cents%n", amountCents);
        return amountCents > 0 && amountCents <= 500_000;
    }
}