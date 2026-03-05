package testingLab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MiddleEarthBattleTest {

    @Test
    public void pelosoVsOrco_malGana() {
        Ejercito bien = new Ejercito();
        bien.añadirRaza(Raza.PELOSO, 1);
        Ejercito mal = new Ejercito();
        mal.añadirRaza(Raza.ORCO, 1);
        assertEquals(Batalla.Resultado.MAL, Batalla.calcularResultado(bien, mal));
    }

    @Test
    public void dosPelosesVsOrco_empate() {
        Ejercito bien = new Ejercito();
        bien.añadirRaza(Raza.PELOSO, 2);
        Ejercito mal = new Ejercito();
        mal.añadirRaza(Raza.ORCO, 1);
        assertEquals(Batalla.Resultado.EMPATE, Batalla.calcularResultado(bien, mal));
    }

    @Test
    public void tresPelosesVsOrco_bienGana() {
        Ejercito bien = new Ejercito();
        bien.añadirRaza(Raza.PELOSO, 3);
        Ejercito mal = new Ejercito();
        mal.añadirRaza(Raza.ORCO, 1);
        assertEquals(Batalla.Resultado.BIEN, Batalla.calcularResultado(bien, mal));
    }

    @Test
    public void elfosVsTrolls_empate() {
        Ejercito bien = new Ejercito();
        bien.añadirRaza(Raza.ELFO, 1);
        Ejercito mal = new Ejercito();
        mal.añadirRaza(Raza.TROLL, 1);
        assertEquals(Batalla.Resultado.EMPATE, Batalla.calcularResultado(bien, mal));
    }
}