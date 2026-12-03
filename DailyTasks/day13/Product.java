public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private boolean inStock;

    public Product(int id, String name, String category,
                   double price, boolean inStock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.inStock = inStock;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public boolean isInStock() {
        return inStock;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + category +
                " | Rs." + price + " | In Stock: " + inStock;
    }
}