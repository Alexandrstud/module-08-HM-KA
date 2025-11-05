package m8.hm.adapter;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IPaymentProcessor> processors = new ArrayList<>();

        processors.add(new PayPalPaymentProcessor("merchant-123"));
        processors.add(new StripePaymentAdapter(new StripePaymentService("sk_test_ABC")));
        processors.add(new LegacyPaymentAdapter(new LegacyPaymentService()));

        double[] amounts = {10.0, 123.45, 6000.00};

        for (double amt : amounts) {
            System.out.printf("=== Processing amount %.2f ===%n", amt);
            for (IPaymentProcessor p : processors) {
                boolean result = p.ProcessPayment(amt);
                System.out.printf("Processor %s result=%s%n", p.getClass().getSimpleName(), result);
            }
            System.out.println();
        }
    }
}