package testingLab;

import java.util.HashMap;
import java.util.Map;

public class Ejercito {

    private final Map<Raza, Integer> integrantes;

    public Ejercito() {
        this.integrantes = new HashMap<>();
    }

    public void añadirRaza(Raza raza, int cantidad) {
        integrantes.put(raza, integrantes.getOrDefault(raza, 0) + cantidad);
    }

    public int getPuntuacion() {
        int total = 0;
        for (Map.Entry<Raza, Integer> entrada : integrantes.entrySet()) {
            total += entrada.getKey().getValor() * entrada.getValue();
        }
        return total;
    }

    public Map<Raza, Integer> getIntegrantes() {
        return integrantes;
    }
}