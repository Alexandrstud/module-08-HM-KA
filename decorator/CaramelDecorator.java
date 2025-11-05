package m8.hm.decorator;

public class CaramelDecorator extends BeverageDecorator {
    private final double caramelCost = 0.70;

    public CaramelDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Caramel";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + caramelCost;
    }
}