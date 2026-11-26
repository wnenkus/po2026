package agh.po.symulator;
import java.util.Map;
import org.junit.Test;

import static org.junit.Assert.*;


public class PozycjaTest {

    @Test
    public void celNieMozeBycNull() {
        Pozycja p = new Pozycja(0, 0);
        assertThrows(IllegalArgumentException.class, () -> p.przemiesc(100, 28.8, null));
    }

    @Test
    public void predkoscNieMozeBycUjemna() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        assertThrows(IllegalArgumentException.class, () -> p.przemiesc(100, -10, cel));


    }
    @Test
    public void autoWCeluZostajeNaMiejscu() {
        Pozycja p = new Pozycja(3, 4);
        Pozycja cel = new Pozycja(3, 4);

        p.przemiesc(1000, 100, cel);

        assertEquals(3, p.getX(), 0.0001);
        assertEquals(4, p.getY(), 0.0001);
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
        s.zwiekszObroty();
        s.zwiekszObroty();
        s.zwiekszObroty();
        assertEquals(1000, s.getObroty());
    }

    @Test
    public void obrotyNieSpadajaPonizejJalowych() {
        Silnik s = new Silnik("BMW", "B48", 7000);
        s.uruchom();
        s.zmniejszObroty();
        assertEquals(800, s.getObroty());
    }

}
