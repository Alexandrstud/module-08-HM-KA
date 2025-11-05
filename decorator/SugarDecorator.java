package m8.hm.decorator;

public class SugarDecorator extends BeverageDecorator {
    private final double sugarCost = 0.20;

    public SugarDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + sugarCost;
    }
}