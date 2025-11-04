package daycoffee.decorator;

interface Beverage {
    double getCost();
    String getName();
}

class Espresso implements Beverage {
    @Override
    public double getCost() {
        return 1800.0; // премиум кофе
    }

    @Override
    public String getName() {
        return "Эспрессо";
    }
}

class Tea implements Beverage {
    @Override
    public double getCost() {
        return 1500.0;
    }

    @Override
    public String getName() {
        return "Чай";
    }
}

class Milk implements Beverage {
    @Override
    public double getCost() {
        return 1400.0;
    }

    @Override
    public String getName() {
        return "Молоко";
    }
}

abstract class IngredientDecorator implements Beverage {
    protected Beverage base;

    public IngredientDecorator(Beverage base) {
        this.base = base;
    }

    @Override
    public double getCost() {
        return base.getCost();
    }

    @Override
    public String getName() {
        return base.getName();
    }
}

class Schweppes extends IngredientDecorator {
    public Schweppes(Beverage base) {
        super(base);
    }

    @Override
    public double getCost() {
        return base.getCost() + 250.0;
    }

    @Override
    public String getName() {
        return base.getName() + " + Швепс";
    }
}

class Orange extends IngredientDecorator {
    public Orange(Beverage base) {
        super(base);
    }

    @Override
    public double getCost() {
        return base.getCost() + 200.0;
    }

    @Override
    public String getName() {
        return base.getName() + " + дольки апельсина";
    }
}

class Peach extends IngredientDecorator {
    public Peach(Beverage base) {
        super(base);
    }

    @Override
    public double getCost() {
        return base.getCost() + 280.0;
    }

    @Override
    public String getName() {
        return base.getName() + " + кусочки персика";
    }
}

class Chocolate extends IngredientDecorator {
    public Chocolate(Beverage base) {
        super(base);
    }

    @Override
    public double getCost() {
        return base.getCost() + 320.0;
    }

    @Override
    public String getName() {
        return base.getName() + " + тёртый шоколад";
    }
}

class RosePetals extends IngredientDecorator {
    public RosePetals(Beverage base) {
        super(base);
    }

    @Override
    public double getCost() {
        return base.getCost() + 150.0;
    }

    @Override
    public String getName() {
        return base.getName() + " + лепестки роз";
    }
}

class IceCream extends IngredientDecorator {
    public IceCream(Beverage base) {
        super(base);
    }

    @Override
    public double getCost() {
        return base.getCost() + 400.0;
    }

    @Override
    public String getName() {
        return base.getName() + " + шарик мороженого";
    }
}

class Caramel extends IngredientDecorator {
    public Caramel(Beverage base) {
        super(base);
    }

    @Override
    public double getCost() {
        return base.getCost() + 230.0;
    }

    @Override
    public String getName() {
        return base.getName() + " + карамель";
    }
}

public class DayCoffee {
    public static void main(String[] args) {

        Beverage drink1 = new Espresso();
        drink1 = new Schweppes(drink1);
        drink1 = new RosePetals(drink1);
        printDrink(drink1);

        Beverage drink2 = new Milk();
        drink2 = new Peach(drink2);
        drink2 = new Caramel(drink2);
        printDrink(drink2);

        Beverage drink3 = new Espresso();
        drink3 = new Milk(drink3);
        drink3 = new IceCream(drink3);
        drink3 = new Chocolate(drink3);
        printDrink(drink3);

        Beverage drink4 = new Tea();
        drink4 = new Orange(drink4);
        drink4 = new RosePetals(drink4);
        printDrink(drink4);

        Beverage drink5 = new Milk();
        drink5 = new Peach(drink5);
        drink5 = new Orange(drink5);
        drink5 = new IceCream(drink5);
        printDrink(drink5);
    }

    private static void printDrink(Beverage drink) {
        System.out.printf("%s — %.0f ₸%n", drink.getName(), drink.getCost());
    }
}
