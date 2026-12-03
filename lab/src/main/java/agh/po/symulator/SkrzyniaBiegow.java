package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private int iloscBiegow;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, int iloscBiegow, Sprzeglo sprzeglo) {
        super(producent, model);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        aktualnyBieg = 0;
    }

    public void zwiekszBieg() throws Exception {
        if (!sprzeglo.getStanSprzegla()) {
            throw new Exception("Nie mozna zmienic biegu bez wcisnietego sprzegla");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() throws Exception {
        if (!sprzeglo.getStanSprzegla()) {
            throw new Exception("Nie mozna zmienic biegu bez wcisnietego sprzegla");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
        }
    }

    public void zerujBieg() {
        aktualnyBieg = 0;
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}