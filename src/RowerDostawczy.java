public class RowerDostawczy extends PojazdDostawczy {
    private int liczbaSkrzynek;
    private boolean czyElektryczny;

    public RowerDostawczy(String idPojazdu, String marka, String strefa, double kosztBazowyDnia, int liczbaSkrzynek, boolean czyElektryczny) {
        super(idPojazdu, marka, strefa, kosztBazowyDnia);
        this.liczbaSkrzynek = liczbaSkrzynek;
        this.czyElektryczny = czyElektryczny;
    }

    public int getLiczbaSkrzynek() {
        return liczbaSkrzynek;
    }

    public boolean isCzyElektryczny() {
        return czyElektryczny;
    }

    @Override
    public double obliczKosztDnia() {
        double koszt = getKosztBazowyDnia();

        if(liczbaSkrzynek > 0) {
            koszt += liczbaSkrzynek * 10.0;
        }

        if(czyElektryczny) {
            koszt += 15.0;
        }

        return koszt;
    }

    @Override
    public String pobierzOpisOperacyjny() {
        return "Rower dostawczy: " + pobierzIdPojazdu() +
                "\nMarka: " + getMarka() +
                "\nStrefa: " + getStrefa() +
                "\nLiczba skrzynek: " + liczbaSkrzynek +
                "\nCzy elektryczny? " + czyElektryczny;
    }

    public void naladujBaterie() {
        if(czyElektryczny) {
            System.out.println("Baterie w pojezdzie " + pobierzIdPojazdu() + " zostaly naladowane.");
        } else {
            System.out.println("Rower " + pobierzIdPojazdu() + " nie jest elektryczny!");
        }
    }
}
