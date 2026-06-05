package studyguide.objects.apartment;

/** Concrete class 1: studio apartment with normal final price. */
public class Garsoniera extends Apartament {
    public Garsoniera(String id, String tip, String oras, String zona, double suprafata, double pretMp, double discount) {
        super(id, tip, oras, zona, suprafata, pretMp, discount);
    }

    @Override
    public double pretFinal() {
        return pretBazaCuDiscount();
    }
}

