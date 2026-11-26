package agh.po.symulator;

public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, int maxObroty) {
        super(producent, model);
        this.maxObroty = maxObroty;
        obroty = 0;
    }

    public void uruchom() {
        obroty = 800;
    }

    public void zatrzymaj() {
        obroty = 0;
    }

    public void zwiekszObroty() {
        if (obroty == 0) {
            throw new IllegalStateException("Silnik wylaczony - nie mozna zwiekszyc obrotow");
        }
        if (obroty + 100 <= maxObroty) {
            obroty = obroty + 100;
        } else {
            obroty = maxObroty;
        }
    }

    public void zmniejszObroty() {
        if (obroty == 0) {
            throw new IllegalStateException("Silnik wylaczony - nie mozna zmniejszyc obrotow");
        }
        if (obroty - 100 >= 800) {
            obroty = obroty - 100;
        } else {
            obroty = 800; // nie schodzimy ponizej obrotow jalowych
        }
    }


    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}
