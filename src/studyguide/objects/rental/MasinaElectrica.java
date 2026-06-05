package studyguide.objects.rental;

/** Concrete class 3: electric cars add an included charging/service fee. */
public class MasinaElectrica extends Masina {
    public MasinaElectrica(String id, String marca, String model, String tip, double pretZi, int kmInclusi, String oras) {
        super(id, marca, model, tip, pretZi, kmInclusi, oras);
    }

    @Override
    public double pretInchiriere(int zile) {
        return getPretZi() * zile + 25.0;
    }
}

