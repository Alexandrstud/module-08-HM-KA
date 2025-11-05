package m8.hm.decorator;

public class ChocolateSauceDecorator extends BeverageDecorator {
    private final double chocolateCost = 0.90;

    public ChocolateSauceDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Chocolate Sauce";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + chocolateCost;
    }
}