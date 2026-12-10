package agh.po.symulator;

public class Samochod {
    public static final double A = 0.006; // stala do wzoru v = A * obroty * bieg (km/h)
    private String model;
    private String nrRejestracyjny;
    private double waga; // w kg
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;

    public Samochod(String model, String nrRejestracyjny, double waga,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
    }

    // stary konstruktor zostaje, zeby Main z Lab8 dalej dzialal
    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this("Bez nazwy", "-", 0, silnik, skrzynia, pozycja);
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
    }
    public boolean isWlaczony() {
        return silnik.getObroty() > 0;
    }

    // na luzie albo przy zgaszonym silniku samochod stoi
    public double getPredkosc() {
        int bieg = skrzynia.getAktualnyBieg();
        int obroty = silnik.getObroty();
        if (bieg == 0 || obroty == 0) {
            return 0;
        }
        return A * obroty * bieg;
    }
    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public double getWaga() {
        return waga;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    @Override
    public String toString() {
        return model + " (" + nrRejestracyjny + ")";
    }
}