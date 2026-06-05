package studyguide.objects.apartment;

/** Concrete class 2: two-room apartment adds a small demand bonus. */
public class ApartamentDouaCamere extends Apartament {
    public ApartamentDouaCamere(String id, String tip, String oras, String zona, double suprafata, double pretMp, double discount) {
        super(id, tip, oras, zona, suprafata, pretMp, discount);
    }

    @Override
    public double pretFinal() {
        return pretBazaCuDiscount() * 1.03;
    }
}

