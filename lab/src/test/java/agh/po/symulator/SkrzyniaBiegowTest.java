package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    @Test
    public void biegRosnieIMalejeZeSprzeglem() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktualnyBieg());
        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktualnyBieg());
    }

    @Test
    public void biegNiePrzekraczaIlosciBiegow() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        sprzeglo.wcisnij();
        for (int i = 0; i < 10; i++) {
            skrzynia.zwiekszBieg();
        }
        assertEquals(6, skrzynia.getAktualnyBieg());
    }

    @Test
    public void biegNieSpadaPonizejLuzu() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktualnyBieg());
    }

    @Test(expected = Exception.class)
    public void zwiekszBezSprzeglaRzucaWyjatek() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        skrzynia.zwiekszBieg();
    }

    @Test(expected = Exception.class)
    public void zmniejszBezSprzeglaRzucaWyjatek() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        skrzynia.zmniejszBieg();
    }

    @Test
    public void bezSprzeglaBiegSieNieZmienia() throws Exception {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", 6, sprzeglo);
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();
        try {
            skrzynia.zwiekszBieg();
            fail("Powinien byc wyjatek");
        } catch (Exception e) {
            // oczekiwane
        }
        assertEquals(1, skrzynia.getAktualnyBieg());
    }
}