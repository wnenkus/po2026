package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void jedenKrokWeWlasciwaStroneOWlasciwyOdcinek() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        p.przemiesc(0.1, 10, cel); // krok = 10 * 0.1 = 1
        assertEquals(0.6, p.getX(), 0.0001);
        assertEquals(0.8, p.getY(), 0.0001);
    }

    @Test
    public void krokWUjemnymKierunku() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(-3, -4);
        p.przemiesc(0.1, 10, cel);
        assertEquals(-0.6, p.getX(), 0.0001);
        assertEquals(-0.8, p.getY(), 0.0001);
    }

    @Test
    public void popieciuKrokachJestWCelu() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        for (int i = 0; i < 5; i++) {
            p.przemiesc(0.1, 10, cel);
        }
        assertEquals(3, p.getX(), 0.0001);
        assertEquals(4, p.getY(), 0.0001);
    }

    @Test
    public void nieprzeskakujeCelu() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        p.przemiesc(0.1, 100, cel); // krok = 10, a odleglosc tylko 5
        assertEquals(3, p.getX(), 0.0001);
        assertEquals(4, p.getY(), 0.0001);
    }

    @Test
    public void autoWCeluZostajeNaMiejscu() {
        Pozycja p = new Pozycja(3, 4);
        Pozycja cel = new Pozycja(3, 4);
        p.przemiesc(0.1, 10, cel);
        assertEquals(3, p.getX(), 0.0001);
        assertEquals(4, p.getY(), 0.0001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void celNieMozeBycNull() {
        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0.1, 10, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void predkoscNieMozeBycUjemna() {
        Pozycja p = new Pozycja(0, 0);
        p.przemiesc(0.1, -10, new Pozycja(3, 4));
    }
}