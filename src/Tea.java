public class Tea extends Beverage {
    public Tea(String temperature) {
        this.name = "Tea";
        this.temperature = temperature;
    }

    public boolean supportsMilk() {
        return false;
    }

    public boolean supportsShots() {
        return false;
    }
}