package m8.hm.decorator;

public class Espresso implements Beverage {
    private final String description = "Espresso";
    private final double cost = 1.50;

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getCost() {
        return cost;
    }
}