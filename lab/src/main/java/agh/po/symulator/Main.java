package agh.po.symulator;

public class Main {
    public static void main(String[] args) throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("firma", "model");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("firma", "model", 6, sprzeglo);
        Silnik silnik = new Silnik("firma", "model", 6000);
        Pozycja pozycja = new Pozycja(0, 0);

        Samochod autko = new Samochod(silnik, skrzynia, pozycja);
        autko.wlacz();
        System.out.println("Obroty po starcie: " + silnik.getObroty());

        // zmiana biegow przy wcisnietym sprzegle
        try {
            sprzeglo.wcisnij();
            skrzynia.zwiekszBieg();
            skrzynia.zwiekszBieg();
            System.out.println("Bieg: " + skrzynia.getAktualnyBieg());
            skrzynia.zmniejszBieg();
            System.out.println("Bieg po zmniejszeniu: " + skrzynia.getAktualnyBieg());
            sprzeglo.zwolnij();
        } catch (Exception e) {
            System.out.println("Blad: " + e.getMessage());
        }

        // proba zmiany biegu bez sprzegla -> wyjatek
        try {
            skrzynia.zwiekszBieg();
        } catch (Exception e) {
            System.out.println("Blad: " + e.getMessage() + " (bieg nadal " + skrzynia.getAktualnyBieg() + ")");
        }

        // petla symulacji ruchu do celu
        Pozycja cel = new Pozycja(3, 4);
        double dt = 0.1;
        double v = 10;
        int nrKroku = 0;
        System.out.println("Start: " + pozycja.getPozycja());
        while (!pozycja.jestW(cel)) {
            pozycja.przemiesc(dt, v, cel);
            nrKroku++;
            System.out.println("Krok " + nrKroku + ": " + pozycja.getPozycja());
        }

        autko.wylacz();
        System.out.println("Obroty i bieg po wylaczeniu: " + silnik.getObroty() + " " + skrzynia.getAktualnyBieg());

        Sprzeglo sprzeglo2 = new Sprzeglo("firma", "model");
        Samochod auto2 = new Samochod(new Silnik("firma", "model", 6000),
                new SkrzyniaBiegow("firma", "model", 6, sprzeglo2), new Pozycja(0, 0));
        auto2.wlacz();
        auto2.wcisnijSprzeglo();
        auto2.zwiekszBieg();
        auto2.zwiekszBieg();
        auto2.zwolnijSprzeglo();
        auto2.jedzDo(new Pozycja(100, 0));
        for (int i = 1; i <= 20; i++) { // 20 x 100 ms = 2 s
            Thread.sleep(100);
            System.out.println("t = " + i * 100 + " ms: " + auto2.getPozycja().getPozycja());
        }
    }
}