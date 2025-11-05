package m8.hm.decorator;

public class Latte implements Beverage {
    private final String description = "Latte";
    private final double cost = 2.50;

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getCost() {
        return cost;
    }
}