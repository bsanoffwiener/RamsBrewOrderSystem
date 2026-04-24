public class Latte extends Beverage {
    public Latte(String temperature) {
        this.name = "Latte";
        this.temperature = temperature;
    }

    public boolean supportsMilk() {
        return true;
    }

    public boolean supportsShots() {
        return true;
    }
}