import java.time.LocalDate;

public class Subscription {
    private int id;
    private String customerName;
    private LocalDate startDate;
    private int durationMonths;
    private int graceDays;

    public Subscription(int id, String customerName,
                        LocalDate startDate, int durationMonths,
                        int graceDays) {
        this.id = id;
        this.customerName = customerName;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.graceDays = graceDays;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getExpiryDate() {
        return startDate.plusMonths(durationMonths);
    }

    public LocalDate getGraceEndDate() {
        return getExpiryDate().plusDays(graceDays);
    }
}