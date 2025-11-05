package m8.hm.decorator;

public class Main {
    public static void main(String[] args) {
        Beverage b1 = new Espresso();
        b1 = new MilkDecorator(b1);
        b1 = new SugarDecorator(b1);
        b1 = new VanillaSyrupDecorator(b1);
        print(b1);

        Beverage b2 = new Latte();
        b2 = new CaramelDecorator(b2);
        b2 = new WhippedCreamDecorator(b2);
        print(b2);

        Beverage b3 = new Mocha();
        b3 = new ChocolateSauceDecorator(b3);
        b3 = new MilkDecorator(b3);
        b3 = new SugarDecorator(b3);
        print(b3);

        Beverage b4 = new Tea();
        b4 = new IceDecorator(b4);
        b4 = new SugarDecorator(b4);
        print(b4);

        Beverage b5 = new Espresso();
        b5 = new MilkDecorator(new MilkDecorator(new SugarDecorator(b5)));
        print(b5);
    }

    private static void print(Beverage b) {
        System.out.printf("%s : $%.2f%n", b.getDescription(), b.getCost());
    }
}