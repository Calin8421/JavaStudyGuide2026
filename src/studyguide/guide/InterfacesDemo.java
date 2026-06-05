package studyguide.guide;

import studyguide.objects.ImmutableMoney;
import studyguide.objects.Invoice;
import studyguide.objects.Payable;
import studyguide.objects.Report;
import studyguide.objects.SalesReport;
import studyguide.objects.StockReport;

/** Demonstrates interfaces, abstract classes, immutable objects, and hashing. */
public class InterfacesDemo {
    public static void run() {
        StudyPrinter.section("INTERFACES + ABSTRACT CLASSES + IMMUTABLE OBJECTS");

        demonstrateInterface();
        demonstrateAbstractClass();
        demonstrateImmutableObject();
    }

    private static void demonstrateInterface() {
        System.out.println("\n[1] INTERFACE = contract / required behavior");

        /*
         * Payable is an interface.
         * It declares a method:
         *
         *     double amount();
         *
         * Invoice implements Payable in Invoice.java.
         * That means Invoice promises to provide the amount() method.
         */
        Payable invoice = new Invoice("INV-1", 200.0);

        /*
         * The variable type is Payable, not Invoice.
         * We only know that this object can be paid / has amount().
         */
        System.out.println("Payable reference points to an Invoice object.");
        System.out.println("Calling invoice.amount() through the interface returns: " + invoice.amount());
        System.out.println("Main idea: interface says WHAT methods a class must have.");
    }

    private static void demonstrateAbstractClass() {
        System.out.println("\n[2] ABSTRACT CLASS = partial parent class");

        /*
         * Report is abstract, so we cannot write:
         *
         *     new Report(\"demo\");
         *
         * because Report.body() is abstract.
         *
         * But we can create concrete subclasses:
         * - SalesReport extends Report
         * - StockReport extends Report
         */
        Report sales = new SalesReport("Daily sales report", 1250.75);
        Report stock = new StockReport("Warehouse stock report", 37);

        /*
         * Both objects use the inherited header() method from Report,
         * but each subclass has its own body() implementation.
         */
        System.out.println("SalesReport full text:");
        System.out.println(sales.fullText());
        System.out.println("StockReport full text:");
        System.out.println(stock.fullText());
        System.out.println("Main idea: abstract class can share code and force subclasses to complete missing methods.");
    }

    private static void demonstrateImmutableObject() {
        System.out.println("\n[3] IMMUTABLE OBJECT = object that cannot be changed after construction");

        /*
         * ImmutableMoney is:
         * - final class, so it cannot be extended
         * - has private final fields
         * - has no setters
         *
         * After this object is created, there is no method that can change
         * currency or value.
         */
        ImmutableMoney money = new ImmutableMoney("EUR", 99.99);
        ImmutableMoney sameMoney = new ImmutableMoney("EUR", 99.99);

        System.out.println("Created immutable object: " + money);
        System.out.println("money.getCurrency() returns: " + money.getCurrency());
        System.out.println("money.getValue() returns: " + money.getValue());
        System.out.println("There is no setCurrency() or setValue() method to call.");
        System.out.println("money.equals(sameMoney) returns true because values match: " + money.equals(sameMoney));
        System.out.println("money.hashCode() == sameMoney.hashCode() returns: "
                + (money.hashCode() == sameMoney.hashCode()));
        System.out.println("Main idea: immutable objects are safe value objects.");
    }
}
