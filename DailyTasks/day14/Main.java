import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = SalesAnalytics.generateOrders();

        System.out.println("TOTAL ORDERS: " + orders.size());

        SalesAnalytics.analyse(orders);
    }
}