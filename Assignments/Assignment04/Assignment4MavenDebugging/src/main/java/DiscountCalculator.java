
public class DiscountCalculator {

    public double calculateDiscount(double amount) {

        // Intentionally added logical error
        if (amount >= 1000) {
            return amount * 0.10;
        }

        return 0;
    }

    public static void main(String[] args) {

        DiscountCalculator calculator =
                new DiscountCalculator();

        double amount = 1000;

        double discount =
                calculator.calculateDiscount(amount);

        double finalAmount = amount - discount;

        System.out.println("Purchase Amount: " + amount);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}
