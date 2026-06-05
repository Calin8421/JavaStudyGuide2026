package studyguide.objects.rental;

/** Concrete class 2: SUV cars add a small comfort multiplier. */
public class MasinaSuv extends Masina {
    public MasinaSuv(String id, String marca, String model, String tip, double pretZi, int kmInclusi, String oras) {
        super(id, marca, model, tip, pretZi, kmInclusi, oras);
    }

    @Override
    public double pretInchiriere(int zile) {
        return getPretZi() * zile * 1.20;
    }
}

