public class RamsBrewBeverageFactory implements BeverageFactory {

    public Beverage createBeverage(String type, String temperature) {
        switch (type.toLowerCase()) {
            case "coffee":
                return new Coffee(temperature);
            case "latte":
                return new Latte(temperature);
            case "cappuccino":
                return new Cappuccino();
            case "tea":
                return new Tea(temperature);
            default:
                throw new IllegalArgumentException("Invalid beverage type: " + type);
        }
    }
}