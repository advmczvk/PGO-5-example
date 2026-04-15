public class Main {
    public static void main(String[] args) {
        CentrumFloty centrum = new CentrumFloty("Express City");

        PojazdDostawczy auto1 = new SamochodDostawczy("V-101", "Ford", "Centrum", 180.0, 900.0, true);
        PojazdDostawczy auto2 = new SamochodDostawczy("V-102", "Renault", "Polnoc", 165.0, 700.0, false);
        PojazdDostawczy rower1 = new RowerDostawczy("V-201", "Kross", "Centrum", 65.0, 3, true);

        centrum.dodajPojazd(auto1);
        centrum.dodajPojazd(auto2);
        centrum.dodajPojazd(rower1);

        centrum.wypiszRaportFloty();
        System.out.println("Łączny koszt dnia: " + centrum.policzLacznyKosztDnia());

        System.out.println(auto1.pobierzOpisOperacyjny());
        System.out.println(rower1.pobierzOpisOperacyjny());

        if (rower1 instanceof RowerDostawczy) {
            RowerDostawczy rower = (RowerDostawczy) rower1;
            System.out.println("Czy rower jest elektryczny? " + rower.isCzyElektryczny());
            rower.naladujBaterie();
        }

        System.out.println(auto1.equals(new SamochodDostawczy("V-101", "Inna marka", "Zachod", 150.0, 500.0, false)));
        System.out.println(auto1);
    }
}