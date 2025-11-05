package m8.hm.decorator;

public class VanillaSyrupDecorator extends BeverageDecorator {
    private final double vanillaCost = 0.60;

    public VanillaSyrupDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Vanilla Syrup";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + vanillaCost;
    }
}