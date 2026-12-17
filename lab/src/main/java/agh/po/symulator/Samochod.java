package agh.po.symulator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
public class Samochod extends Thread {
    public static final double A = 0.006; // stala do wzoru v = A * obroty * bieg (km/h)
    private String model;
    private String nrRejestracyjny;
    private double waga; // w kg
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja pozycja;
    private volatile Pozycja cel;

    public Samochod(String model, String nrRejestracyjny, double waga,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.pozycja = pozycja;
        setDaemon(true);
        start();
    }


    public Samochod(Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this("Bez nazwy", "-", 0, silnik, skrzynia, pozycja);
    }

    // CopyOnWriteArrayList, bo liste przeglada watek samochodu, a ComboBox (watek JavaFX)
    // w tym samym czasie dopisuje/wypisuje sluchaczy - zwykla ArrayList rzucilaby ConcurrentModificationException
    private final List<SamochodListener> listeners = new CopyOnWriteArrayList<>();


    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1; // 100 ms = 0.1 s
        while (true) {
            Pozycja docelowa = cel; // kopia, bo cel moze sie zmienic w trakcie (klikniecie)
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przemiesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }


    public void wlacz() {
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty() {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty() {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }
    public boolean isWlaczony() {
        return silnik.getObroty() > 0;
    }

    // na luzie albo przy zgaszonym silniku samochod stoi
    public double getPredkosc() {
        int bieg = skrzynia.getAktualnyBieg();
        int obroty = silnik.getObroty();
        if (bieg == 0 || obroty == 0 || skrzynia.getSprzeglo().getStanSprzegla()) {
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