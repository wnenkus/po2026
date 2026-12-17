package agh.po.symulator;

// gotowe silniki do wyboru w oknie dodawania; enum nie trzyma obiektu Silnik,
// tylko tworzy NOWY przy kazdym utworz() - kazdy samochod ma wlasny silnik (wlasne obroty)
public enum RodzajSilnika {
    BENZYNOWY("Benzynowy", "1.6", 120, 6000, 6500),
    DIESEL("Diesel", "2.0 TDI", 165, 9500, 4500);

    private final String producent;
    private final String model;
    private final double waga;
    private final double cena;
    private final int maxObroty;

    RodzajSilnika(String producent, String model, double waga, double cena, int maxObroty) {
        this.producent = producent;
        this.model = model;
        this.waga = waga;
        this.cena = cena;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        Silnik silnik = new Silnik(producent, model, maxObroty);
        silnik.setWaga(waga);
        silnik.setCena(cena);
        return silnik;
    }

    @Override
    public String toString() {
        return producent + " " + model; // to widac w ComboBox
    }
}
