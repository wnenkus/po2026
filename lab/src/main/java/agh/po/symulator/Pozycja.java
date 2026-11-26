package agh.po.symulator;

public class Pozycja {
    public static final double a = 0.036;          // stala do wzoru na predkosc (km/h)
    private static final double kmhNaMms = 3600;    // km/h -> metry na milisekunde
    private static final double krok = 1;           // jeden kroczek = 1 ms

    private double x; // w metrach
    private double y; // w metrach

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

    // dt - ile ms jedziemy, v - predkosc w km/h, cel - dokad jedziemy
    public void przemiesc(int dt, double v, Pozycja cel) {
        if (cel == null) {
            throw new IllegalArgumentException("Cel nie moze byc null");
        }
        if (v < 0) {
            throw new IllegalArgumentException("Predkosc nie moze byc ujemna");
        }

        double vMs = v / kmhNaMms; // km/h -> metry na milisekunde

        for (double t = 0; t < dt; t = t + krok) {
            double odleglosc = Math.sqrt(Math.pow(cel.x - x, 2) + Math.pow(cel.y - y, 2));

            if (odleglosc <= vMs * krok) {
                // dojechalismy - stajemy na celu
                ustawPozycje(cel.x, cel.y);
                break;
            }

            double dx = vMs * krok * (cel.x - x) / odleglosc;
            double dy = vMs * krok * (cel.y - y) / odleglosc;
            aktualizujPozycje(dx, dy);
        }
    }


    public String getPozycja() {
        return "x = " + x + " m, y = " + y + " m";
    }
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

}