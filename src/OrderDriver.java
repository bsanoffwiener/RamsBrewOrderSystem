public class OrderDriver {
    public static void main(String[] args) {
        BeverageFactory factory = new RamsBrewBeverageFactory();

        Beverage latte = new CustomBeverageBuilder(
                factory.createBeverage("latte", "Iced"))
                .setSize("Large")
                .setMilk("Oat")
                .setShots(2)
                .setSweetener("Honey")
                .build();

        Beverage tea = new CustomBeverageBuilder(
                factory.createBeverage("tea", "Hot"))
                .setSize("Medium")
                .setMilk("Almond") // ignored because Tea does not support milk
                .setShots(3)       // ignored because Tea does not support espresso shots
                .setSweetener("Stevia")
                .build();

        Order order = new Order(new TakeOutOrder());
        order.addBeverage(latte);
        order.addBeverage(tea);

        order.printOrder();
    }
}