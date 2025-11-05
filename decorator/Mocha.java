package m8.hm.decorator;

public class Mocha implements Beverage {
    private final String description = "Mocha";
    private final double cost = 3.00;

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getCost() {
        return cost;
    }
}