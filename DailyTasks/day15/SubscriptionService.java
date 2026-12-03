import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class SubscriptionService {

    private List<Subscription> subscriptions = new ArrayList<>();

    public void addSubscription(Subscription s) {
        subscriptions.add(s);
    }

    // Optional: Search subscription by ID
    public Optional<Subscription> findById(int id) {
        return subscriptions.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    // Calculate remaining days
    public long daysRemaining(Subscription s) {
        return ChronoUnit.DAYS.between(
                LocalDate.now(), s.getExpiryDate());
    }

    // Check subscription status
    public String checkStatus(Subscription s) {
        LocalDate today = LocalDate.now();

        if (!today.isAfter(s.getExpiryDate())) {
            return "ACTIVE";
        } else if (!today.isAfter(s.getGraceEndDate())) {
            return "GRACE PERIOD";
        } else {
            return "EXPIRED";
        }
    }

    // Find subscription or throw custom exception
    public Subscription getSubscription(int id) {
        return findById(id).orElseThrow(
                () -> new SubscriptionNotFoundException(
                        "Subscription ID " + id + " not found"));
    }
}