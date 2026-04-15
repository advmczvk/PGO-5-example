import java.util.Objects;

public class PojazdDostawczy {
    private String idPojazdu;
    private String marka;
    private String strefa;
    private double kosztBazowyDnia;

    public PojazdDostawczy(String idPojazdu, String marka, String strefa, double kosztBazowyDnia) {
        this.idPojazdu = idPojazdu;
        this.marka = marka;
        this.strefa = strefa;
        this.kosztBazowyDnia = kosztBazowyDnia;
    }

    public String pobierzIdPojazdu() {
        return idPojazdu;
    }

    public String getMarka() {
        return marka;
    }

    public String getStrefa() {
        return strefa;
    }

    public double getKosztBazowyDnia() {
        return kosztBazowyDnia;
    }

    public double obliczKosztDnia() {
        return kosztBazowyDnia;
    }

    public String pobierzOpisOperacyjny() {
        return "Pojazd: " + idPojazdu +
                "\nMarka: " + marka +
                "\nStrefa: " + strefa;
    }

    @Override
    public String toString() {
        return "PojazdDostawczy{" +
                "idPojazdu='" + idPojazdu + '\'' +
                ", marka='" + marka + '\'' +
                ", strefa='" + strefa + '\'' +
                ", kosztBazowyDnia=" + kosztBazowyDnia +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PojazdDostawczy that = (PojazdDostawczy) o;
        return this.idPojazdu.equals(that.idPojazdu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPojazdu);
    }
}
