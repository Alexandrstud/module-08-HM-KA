package m8.hm.decorator;

public class MilkDecorator extends BeverageDecorator {
    private final double milkCost = 0.50;

    public MilkDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + milkCost;
    }
}