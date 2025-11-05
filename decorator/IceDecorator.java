package m8.hm.decorator;

public class IceDecorator extends BeverageDecorator {
    private final double iceCost = 0.10;

    public IceDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Ice";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + iceCost;
    }
}