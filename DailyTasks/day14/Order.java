import java.util.List;

public class Order {
    private int orderId;
    private String customer;
    private String category;
    private String status;
    private double amount;
    private List<String> products;

    public Order(int orderId, String customer, String category,
                 String status, double amount, List<String> products) {
        this.orderId = orderId;
        this.customer = customer;
        this.category = category;
        this.status = status;
        this.amount = amount;
        this.products = products;
    }

    public String getCustomer() {
        return customer;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        return "Order " + orderId + " - " + customer +
                " - " + status + " - Rs." + amount;
    }
}