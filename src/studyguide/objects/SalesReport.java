package studyguide.objects;

/** Concrete class that extends the abstract Report class. */
public class SalesReport extends Report {
    private final double totalSales;

    public SalesReport(String title, double totalSales) {
        super(title);
        this.totalSales = totalSales;
    }

    @Override
    public String body() {
        return "Sales total = " + totalSales;
    }
}

