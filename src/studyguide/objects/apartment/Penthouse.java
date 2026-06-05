package studyguide.objects.apartment;

/** Concrete class 3: penthouse adds a premium multiplier. */
public class Penthouse extends Apartament {
    public Penthouse(String id, String tip, String oras, String zona, double suprafata, double pretMp, double discount) {
        super(id, tip, oras, zona, suprafata, pretMp, discount);
    }

    @Override
    public double pretFinal() {
        return pretBazaCuDiscount() * 1.08;
    }
}

