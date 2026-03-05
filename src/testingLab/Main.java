package testingLab;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== EJÉRCITO DEL BIEN ===");
        System.out.println("Razas: PELOSO(1), SUREÑO_BUENO(2), ENANO(3), NUMENOREANO(4), ELFO(5)");

        Ejercito ejercitoBien = new Ejercito();
        while (true) {
            System.out.print("Introduce la raza: ");
            String nombre = scanner.nextLine().trim().toUpperCase();
            try {
                Raza raza = Raza.valueOf(nombre);
                if (raza.esMalvada()) {
                    System.out.println("Esa es una raza malvada. Usa razas bondadosas.");
                    continue;
                }
                System.out.print("¿Cuántos integrantes? ");
                int cantidad = Integer.parseInt(scanner.nextLine().trim());
                ejercitoBien.añadirRaza(raza, cantidad);
            } catch (IllegalArgumentException e) {
                System.out.println("Raza no reconocida. Prueba con: PELOSO, SUREÑO_BUENO, ENANO, NUMENOREANO, ELFO");
                continue;
            }
            System.out.print("¿Añadir otra raza? (s/n): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("s")) break;
        }

        System.out.println("\n=== EJÉRCITO DEL MAL ===");
        System.out.println("Razas: SUREÑO_MALO(2), ORCO(2), GOBLIN(2), HUARGO(3), TROLL(5)");

        Ejercito ejercitoMal = new Ejercito();
        while (true) {
            System.out.print("Introduce la raza: ");
            String nombre = scanner.nextLine().trim().toUpperCase();
            try {
                Raza raza = Raza.valueOf(nombre);
                if (!raza.esMalvada()) {
                    System.out.println("Esa es una raza bondadosa. Usa razas malvadas.");
                    continue;
                }
                System.out.print("¿Cuántos integrantes? ");
                int cantidad = Integer.parseInt(scanner.nextLine().trim());
                ejercitoMal.añadirRaza(raza, cantidad);
            } catch (IllegalArgumentException e) {
                System.out.println("Raza no reconocida. Prueba con: SUREÑO_MALO, ORCO, GOBLIN, HUARGO, TROLL");
                continue;
            }
            System.out.print("¿Añadir otra raza? (s/n): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("s")) break;
        }

      
        Batalla.Resultado resultado = Batalla.calcularResultado(ejercitoBien, ejercitoMal);

        System.out.println("\n=== RESULTADO DE LA BATALLA ===");
        System.out.println("Puntuación del Bien: " + ejercitoBien.getPuntuacion());
        System.out.println("Puntuación del Mal:  " + ejercitoMal.getPuntuacion());

        switch (resultado) {
            case BIEN   -> System.out.println("¡Victoria del BIEN! La Tierra Media está a salvo.");
            case MAL    -> System.out.println("¡Victoria del MAL! Sauron domina la Tierra Media.");
            case EMPATE -> System.out.println("¡EMPATE! La batalla continúa...");
        }

        scanner.close();
    }
}
