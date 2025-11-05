package m8.hm.decorator;

public class WhippedCreamDecorator extends BeverageDecorator {
    private final double creamCost = 0.80;

    public WhippedCreamDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + creamCost;
    }
}