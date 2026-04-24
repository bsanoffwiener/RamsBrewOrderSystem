public class Cappuccino extends Beverage {
    public Cappuccino() {
        this.name = "Cappuccino";
        this.temperature = "Hot";
    }

    public boolean supportsMilk() {
        return true;
    }

    public boolean supportsShots() {
        return true;
    }
}