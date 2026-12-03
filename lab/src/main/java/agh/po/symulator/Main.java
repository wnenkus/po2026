package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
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
    }
}