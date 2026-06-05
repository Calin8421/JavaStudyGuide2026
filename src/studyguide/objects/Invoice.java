package studyguide.objects;

/** Invoice implements Payable, so it must provide amount(). */
public class Invoice implements Payable {
    private final String number;
    private final double amount;

    public Invoice(String number, double amount) {
        this.number = number;
        this.amount = amount;
    }

    @Override
    public double amount() {
        return amount;
    }

    @Override
    public String toString() {
        return number + ": " + amount;
    }
}

