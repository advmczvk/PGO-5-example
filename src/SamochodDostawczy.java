public class SamochodDostawczy extends PojazdDostawczy {
    private double ladownoscKg;
    private boolean czyChlodnia;


    public SamochodDostawczy(String idPojazdu, String marka, String strefa, double kosztBazowyDnia, double ladownoscKg, boolean czyChlodnia) {
        super(idPojazdu, marka, strefa, kosztBazowyDnia);
        this.ladownoscKg = ladownoscKg;
        this.czyChlodnia = czyChlodnia;
    }

    public double getLadownoscKg() {
        return ladownoscKg;
    }

    public boolean isCzyChlodnia() {
        return czyChlodnia;
    }

    @Override
    public double obliczKosztDnia() {
        double koszt = getKosztBazowyDnia();

        if(czyChlodnia) {
            koszt += 40.0;
        }

        if(ladownoscKg > 800) {
            koszt += 25.0;
        }

        return koszt;
    }

    @Override
    public String pobierzOpisOperacyjny() {
        return "Samochod dostawczy: " + pobierzIdPojazdu() +
                "\nMarka: " + getMarka() +
                "\nStrefa: " + getStrefa() +
                "\nLadownosc: " + ladownoscKg +
                "\nCzy chlodnia? " + czyChlodnia;
    }

    public void wlaczTrybChlodniczy() {
        if(czyChlodnia) {
            System.out.println("Uruchomiono tryb chlodni w samochodzie " + pobierzIdPojazdu());
        } else {
            System.out.println("Samochod " + pobierzIdPojazdu() + " nie jest wyposazony w chlodnie");
        }
    }

    @Override
    public String toString() {
        return "SamochodDostawczy{" +
                "idPojazdu=" + pobierzIdPojazdu() +
                ", marka=" + getMarka() +
                ", strefa=" + getStrefa() +
                ", kosztDnia=" + getKosztBazowyDnia() +
                ", ladownoscKg=" + ladownoscKg +
                ", czyChlodnia=" + czyChlodnia +
                '}';
    }
}
