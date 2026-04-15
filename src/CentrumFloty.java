import java.util.ArrayList;

public class CentrumFloty {
    private String nazwa;
    private ArrayList<PojazdDostawczy> pojazdy;

    public CentrumFloty(String nazwa) {
        this.nazwa = nazwa;
        this.pojazdy = new ArrayList<>();
    }

    public void dodajPojazd(PojazdDostawczy pojazd) {
        this.pojazdy.add(pojazd);
    }

    public void wypiszRaportFloty() {
        System.out.println("----RAPORT FLOTY----");
        for(PojazdDostawczy p : pojazdy) {
            System.out.println(p.pobierzOpisOperacyjny());
            System.out.println("-----------------");
        }
    }

    public double policzLacznyKosztDnia() {
        double lacznyKoszt = 0;
        for(PojazdDostawczy p : pojazdy) {
            lacznyKoszt += p.obliczKosztDnia();
        }

        return lacznyKoszt;
    }

    public PojazdDostawczy znajdzPoId(String idPojazdu) {
        for(PojazdDostawczy pojazd : pojazdy) {
            if(pojazd.pobierzIdPojazdu().equals(idPojazdu)) {
                return pojazd;
            }
        }

        return null;
    }

    public void wypiszPojazdyElektryczne() {
        System.out.println("-----POJAZDY ELEKTRYCZNE-----");

        for(PojazdDostawczy pojazd : pojazdy) {
            if(pojazd instanceof RowerDostawczy) {
                RowerDostawczy rower = (RowerDostawczy) pojazd;

                if(rower.isCzyElektryczny()) {
                    System.out.println(rower.pobierzOpisOperacyjny());
                    System.out.println("-------------------");
                }
            }
        }
    }
}
