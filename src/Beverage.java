public abstract class Beverage {
    protected String name;
    protected String temperature;
    protected String size;
    protected String milk;
    protected int shots;
    protected String sweetener;

    public abstract boolean supportsMilk();
    public abstract boolean supportsShots();

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setMilk(String milk) {
        this.milk = milk;
    }

    public void setShots(int shots) {
        this.shots = shots;
    }

    public void setSweetener(String sweetener) {
        this.sweetener = sweetener;
    }

    public String getDescription() {
        return name + " (" + temperature + "), Size: " + size +
                ", Milk: " + (milk == null ? "N/A" : milk) +
                ", Shots: " + (shots == 0 ? "N/A" : shots) +
                ", Sweetener: " + sweetener;
    }
}