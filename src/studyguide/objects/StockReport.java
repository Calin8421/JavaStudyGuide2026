package studyguide.objects;

/** Another concrete class that extends the abstract Report class. */
public class StockReport extends Report {
    private final int availableItems;

    public StockReport(String title, int availableItems) {
        super(title);
        this.availableItems = availableItems;
    }

    @Override
    public String body() {
        return "Available stock items = " + availableItems;
    }
}

