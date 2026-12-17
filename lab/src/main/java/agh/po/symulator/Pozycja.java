package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void ustawPozycje(double newx, double newy) {
        x = newx;
        y = newy;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        x = x + deltaX;
        y = y + deltaY;
    }

    // jeden krok symulacji: dt - czas kroku w sekundach, v - predkosc (jednostki/s), cel - dokad jedziemy
    public void przemiesc(double dt, double v, Pozycja cel) {
        if (cel == null) {
            throw new IllegalArgumentException("Cel nie moze byc null");
        }
        if (v < 0) {
            throw new IllegalArgumentException("Predkosc nie moze byc ujemna");
        }

        double dx = cel.x - x;
        double dy = cel.y - y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy); // Pitagoras
        double krok = v * dt;                            // ile przejedziemy w czasie dt

        // stoimy w celu albo krok siega celu -> ustawiamy sie dokladnie w celu (bez przeskoku)
        if (krok >= odleglosc) {
            ustawPozycje(cel.x, cel.y);
            return;
        }

        // wektor do celu dzielimy przez jego dlugosc (normalizacja) i mnozymy przez dlugosc kroku
        aktualizujPozycje(dx / odleglosc * krok, dy / odleglosc * krok);
    }
    public boolean rowna(Pozycja inna) {
        final double EPS = 0.001;
        return Math.abs(x - inna.x) < EPS && Math.abs(y - inna.y) < EPS;
    }
    public boolean jestW(Pozycja inna) {
        return x == inna.x && y == inna.y;
    }

    public String getPozycja() {
        return "x = " + x + ", y = " + y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}