package agh.po.symulator;

public class Komponent {
    private String producent;
    private String model;
    private double cena; // w zl
    private double waga; // w kg

    public Komponent(String producent, String model) {
        this.producent = producent;
        this.model = model;
    }

    public String getProducent() {
        return producent;
    }

    public String getModel() {
        return model;
    }

    // nazwa wyswietlana w oknie, np. "Bosch M1"
    public String getNazwa() {
        return producent + " " + model;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public double getWaga() {
        return waga;
    }

    public void setWaga(double waga) {
        this.waga = waga;
    }
}