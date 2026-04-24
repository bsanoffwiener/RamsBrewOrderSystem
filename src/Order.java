import java.util.ArrayList;

public class Order {
    private ArrayList<Beverage> beverages;
    private OrderType orderType;

    public Order(OrderType orderType) {
        this.orderType = orderType;
        this.beverages = new ArrayList<>();
    }

    public void addBeverage(Beverage beverage) {
        beverages.add(beverage);
    }

    public void printOrder() {
        System.out.println("Ram's Brew Coffee Shop Order");
        System.out.println("Order Type: " + orderType.getOrderType());
        System.out.println("-----------------------------");

        for (Beverage beverage : beverages) {
            System.out.println(beverage.getDescription());
        }
    }
}