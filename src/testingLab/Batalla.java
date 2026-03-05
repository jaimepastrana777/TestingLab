package testingLab;

public class Batalla {

    public enum Resultado {
        BIEN, MAL, EMPATE
    }

    public static Resultado calcularResultado(Ejercito ejercitoBien, Ejercito ejercitoMal) {
        int puntosBien = ejercitoBien.getPuntuacion();
        int puntosMal = ejercitoMal.getPuntuacion();

        if (puntosBien > puntosMal) {
            return Resultado.BIEN;
        } else if (puntosMal > puntosBien) {
            return Resultado.MAL;
        } else {
            return Resultado.EMPATE;
        }
    }
}
