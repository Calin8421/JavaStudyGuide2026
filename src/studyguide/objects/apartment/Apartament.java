package studyguide.objects.apartment;

/**
 * Exam-style abstract class for apartment offers.
 *
 * The concrete subclasses below change how the final price is computed.
 */
public abstract class Apartament implements Evaluabil, Comparable<Apartament> {
    private final String id;
    private final String tip;
    private final String oras;
    private final String zona;
    private final double suprafata;
    private final double pretMp;
    private final double discount;

    public Apartament(String id, String tip, String oras, String zona, double suprafata, double pretMp, double discount) {
        this.id = id;
        this.tip = tip;
        this.oras = oras;
        this.zona = zona;
        this.suprafata = suprafata;
        this.pretMp = pretMp;
        this.discount = discount;
    }

    public String getId() {
        return id;
    }

    public String getTip() {
        return tip;
    }

    public String getOras() {
        return oras;
    }

    public String getZona() {
        return zona;
    }

    public double getSuprafata() {
        return suprafata;
    }

    public double getPretMp() {
        return pretMp;
    }

    public double getDiscount() {
        return discount;
    }

    protected double pretBazaCuDiscount() {
        return suprafata * pretMp * (1.0 - discount);
    }

    public String linieRaport() {
        return id + ";" + tip + ";" + oras + ";" + zona + ";" + pretFinal();
    }

    /** Natural order: most expensive final price first. */
    @Override
    public int compareTo(Apartament other) {
        return Double.compare(other.pretFinal(), this.pretFinal());
    }

    @Override
    public String toString() {
        return id + ";" + tip + ";" + oras + ";" + zona + ";" + suprafata + ";" + pretMp + ";" + discount;
    }
}

