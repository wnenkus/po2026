package agh.po.symulator;

import org.junit.Test;

import static org.junit.Assert.*;

public class SilnikTest {

    @Test
    public void uruchomDajeObrotyJalowe() {
        Silnik s = new Silnik("BMW", "B48", 7000);
        s.uruchom();
        assertEquals(800, s.getObroty());
    }

    @Test
    public void zwiekszObrotyDodaje100() {
        Silnik s = new Silnik("BMW", "B48", 7000);
        s.uruchom();
        s.zwiekszObroty();
        assertEquals(900, s.getObroty());
    }

    @Test
    public void obrotyNiePrzekraczajaMax() {
        Silnik s = new Silnik("BMW", "B48", 1000);
        s.uruchom();
        for (int i = 0; i < 10; i++) {
            s.zwiekszObroty();
        }
        assertEquals(1000, s.getObroty());
    }

    @Test
    public void obrotyNieSpadajaPonizejJalowych() {
        Silnik s = new Silnik("BMW", "B48", 7000);
        s.uruchom();
        s.zwiekszObroty();
        s.zmniejszObroty();
        s.zmniejszObroty();
        assertEquals(800, s.getObroty());
    }

    @Test
    public void zatrzymajZerujeObroty() {
        Silnik s = new Silnik("BMW", "B48", 7000);
        s.uruchom();
        s.zwiekszObroty();
        s.zatrzymaj();
        assertEquals(0, s.getObroty());
    }
}