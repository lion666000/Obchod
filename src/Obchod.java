public class Obchod {
    private int pocetPolozek = 50;

    public int getPocetPolozek() {
        return pocetPolozek;
    }

    public synchronized void nakup(int pocet){
        if (pocet <= pocetPolozek){
            pocetPolozek = pocetPolozek - pocet;
            System.out.println("Bylo odebráno " + pocet + " položek, na skladě zbývá " + pocetPolozek + ".");
        }
        else {
            System.out.println("Není dostatek zboží na skladě");
        }
    }

    public synchronized void dopln(int pocet){
        pocetPolozek = pocetPolozek + pocet;
        System.out.println("Bylo doplněno " + pocet + " položek, na skladě je nyní " +  pocetPolozek + ".");
    }
}
