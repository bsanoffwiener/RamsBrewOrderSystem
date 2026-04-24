public class Coffee extends Beverage {
    public Coffee(String temperature) {
        this.name = "Coffee";
        this.temperature = temperature;
    }

    public boolean supportsMilk() {
        return true;
    }

    public boolean supportsShots() {
        return false;
    }
}