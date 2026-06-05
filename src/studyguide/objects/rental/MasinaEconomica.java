package studyguide.objects.rental;

/** Concrete class 1: economy cars use the base daily price. */
public class MasinaEconomica extends Masina {
    public MasinaEconomica(String id, String marca, String model, String tip, double pretZi, int kmInclusi, String oras) {
        super(id, marca, model, tip, pretZi, kmInclusi, oras);
    }

    @Override
    public double pretInchiriere(int zile) {
        return getPretZi() * zile;
    }
}

