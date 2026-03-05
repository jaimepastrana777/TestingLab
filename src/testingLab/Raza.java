package testingLab;

public enum Raza {
    PELOSO(1, false),
    SUREÑO_BUENO(2, false),
    ENANO(3, false),
    NUMENOREANO(4, false),
    ELFO(5, false),
    SUREÑO_MALO(2, true),
    ORCO(2, true),
    GOBLIN(2, true),
    HUARGO(3, true),
    TROLL(5, true);

    private final int valor;
    private final boolean esMalvada;

    Raza(int valor, boolean esMalvada) {
        this.valor = valor;
        this.esMalvada = esMalvada;
    }

    public int getValor() {
        return valor;
    }

    public boolean esMalvada() {
        return esMalvada;
    }
}