import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SubscriptionService service = new SubscriptionService();

        // Sample subscriptions
        service.addSubscription(new Subscription(
                101, "Arun", LocalDate.now().minusMonths(2), 3, 7));

        service.addSubscription(new Subscription(
                102, "Bala", LocalDate.now(), 6, 10));

        System.out.print("Enter Subscription ID: ");
        int id = sc.nextInt();

        try {
            Subscription s = service.getSubscription(id);

            System.out.println("\n--- SUBSCRIPTION DETAILS ---");
            System.out.println("Customer: " + s.getCustomerName());
            System.out.println("Expiry Date: " + s.getExpiryDate());
            System.out.println("Grace End Date: " + s.getGraceEndDate());
            System.out.println("Days Remaining: " +
                    service.daysRemaining(s));
            System.out.println("Status: " + service.checkStatus(s));

        } catch (SubscriptionNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // IST to UTC conversion
        ZonedDateTime ist = ZonedDateTime.now(
                ZoneId.of("Asia/Kolkata"));

        ZonedDateTime utc = ist.withZoneSameInstant(
                ZoneOffset.UTC);

        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss z");

        System.out.println("\n--- TIME CONVERSION ---");
        System.out.println("IST: " + ist.format(format));
        System.out.println("UTC: " + utc.format(format));

        sc.close();
    }
}