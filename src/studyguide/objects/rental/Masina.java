package studyguide.objects.rental;

/**
 * Exam-style abstract class.
 *
 * It stores common car fields and forces concrete car classes to implement
 * pretInchiriere(int zile) through the Inchiriabila interface.
 */
public abstract class Masina implements Inchiriabila, Comparable<Masina> {
    private final String id;
    private final String marca;
    private final String model;
    private final String tip;
    private final double pretZi;
    private final int kmInclusi;
    private final String oras;

    public Masina(String id, String marca, String model, String tip, double pretZi, int kmInclusi, String oras) {
        this.id = id;
        this.marca = marca;
        this.model = model;
        this.tip = tip;
        this.pretZi = pretZi;
        this.kmInclusi = kmInclusi;
        this.oras = oras;
    }

    public String getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModel() {
        return model;
    }

    public String getTip() {
        return tip;
    }

    public double getPretZi() {
        return pretZi;
    }

    public int getKmInclusi() {
        return kmInclusi;
    }

    public String getOras() {
        return oras;
    }

    public String linieRaport(int zile) {
        return id + ";" + marca + ";" + model + ";" + pretInchiriere(zile);
    }

    /** Natural order: most expensive daily price first. */
    @Override
    public int compareTo(Masina other) {
        return Double.compare(other.pretZi, this.pretZi);
    }

    @Override
    public String toString() {
        return id + ";" + marca + ";" + model + ";" + tip + ";" + pretZi + ";" + kmInclusi + ";" + oras;
    }
}

